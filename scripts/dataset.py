#!/usr/bin/env python3
"""Build, verify, check, and export the tasks. Each task is one project that is assembled from layers."""
import argparse
from concurrent.futures import ThreadPoolExecutor
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import tarfile

ROOT = Path(__file__).resolve().parents[1]
CASES = ROOT / "cases"
BUILD = ROOT / "build/cases"
MIGRATIONS = {"liquibase": "src/main/resources/db/changelog", "flyway": "src/main/resources/db/migration"}
DEPENDENCY = {
  "liquibase": "    <dependency><groupId>org.liquibase</groupId><artifactId>liquibase-core</artifactId></dependency>",
  "flyway": "    <dependency><groupId>org.flywaydb</groupId><artifactId>flyway-core</artifactId></dependency>",
}
CONFIG = {
  "liquibase": "  liquibase:\n    change-log: classpath:db/changelog/master.xml",
  "flyway": "  flyway:\n    locations: classpath:db/migration",
}

def load(case):
  return json.loads((CASES / case / "case.json").read_text())

def copy(source, target):
  if source.is_dir(): shutil.copytree(source, target, dirs_exist_ok=True)

def released(info):
  """The migrations that every environment has: (name, SQL), in order."""
  if info["mode"] == "initial": return []
  layer = ROOT / ("layers/large-released" if info["model"] == "large" else "layers/released")
  result = [("baseline", (layer / "baseline.sql").read_text()), ("seed", (layer / "seed.sql").read_text())]
  if info.get("aligned"): result.append(("next_release", (layer / "align.sql").read_text()))
  extra = CASES / info["id"] / "released.sql"
  if extra.exists(): result.append(("release_update", extra.read_text()))
  return result

def assemble(case, target, applied=False):
  """Assemble the project. With applied, use the migrations as the databases have them, not as the project has them."""
  info = load(case)
  if target.exists(): shutil.rmtree(target)
  copy(ROOT / "layers/common", target)
  copy(ROOT / "layers" / info["model"], target)
  copy(CASES / case / "overlay", target)
  tool = info["tool"]
  for name, marker, value in (("pom.xml", "@MIGRATION_DEPENDENCY@", DEPENDENCY), ("src/main/resources/application.yml", "@MIGRATION_CONFIG@", CONFIG)):
    path = target / name
    path.write_text(path.read_text().replace(marker, value[tool]))
  readme = (ROOT / "layers/README.md").read_text()
  text = {"liquibase": "Liquibase, with the changelogs in `src/main/resources/db/changelog`", "flyway": "Flyway, with the migrations in `src/main/resources/db/migration`"}
  start = "The model has no released schema yet, so no database exists." if info["mode"] == "initial" else \
    "The demonstration database is `var/meridian.mv.db`. It has the released schema and fixed sample rows."
  (target / "README.md").write_text(readme.replace("@TOOL@", text[tool]).replace("@DATABASE@", start))
  folder = target / MIGRATIONS[tool]
  folder.mkdir(parents=True)
  steps = released(info)
  if tool == "flyway":
    for number, (name, sql) in enumerate(steps, 1): (folder / f"V{number}__{name}.sql").write_text(sql)
    copy(CASES / case / ("applied" if applied else "project"), folder)
    if not any(folder.iterdir()): (folder / ".gitkeep").write_text("")
  else:
    files = []
    for number, (name, sql) in enumerate(steps, 1):
      files.append(f"{number:03d}-{name.replace('_', '-')}.sql")
      (folder / files[-1]).write_text(f"--liquibase formatted sql\n--changeset meridian:{name}\n{sql}")
    includes = "".join(f'  <include file="{f}" relativeToChangelogFile="true"/>\n' for f in files)
    (folder / "master.xml").write_text('<?xml version="1.0" encoding="UTF-8"?>\n<databaseChangeLog xmlns="http://www.liquibase.org/xml/ns/dbchangelog"\n'
      '                   xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"\n                   xsi:schemaLocation="http://www.liquibase.org/xml/ns/dbchangelog '
      'https://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-4.31.xsd">\n' + includes + "</databaseChangeLog>\n")
  return info

def java_home():
  return os.environ.get("JAVA_HOME") or sys.exit("Set JAVA_HOME to JDK 21")

def compile_project(project, tool):
  """Compile the project with the verifier next to it. The project directory itself stays clean."""
  work = project.parent / (project.name + ".work")
  if work.exists(): shutil.rmtree(work)
  shutil.copytree(project, work, ignore=shutil.ignore_patterns("target", "var", ".idea"))
  tests = work / "src/test/kotlin"
  if tests.exists(): shutil.rmtree(tests)
  tests.mkdir(parents=True)
  shutil.copy2(ROOT / "verification/src/Verifier.kt", tests)
  shutil.copy2(ROOT / f"verification/{tool}/ToolImpl.kt", tests)
  run = subprocess.run(["mvn", "-q", "-o", "test-compile", "dependency:build-classpath", "-Dmdep.outputFile=target/classpath.txt"],
    cwd=work, capture_output=True, text=True)
  if run.returncode: raise RuntimeError(f"{project.name}: the project does not compile\n{run.stdout[-3000:]}")
  return work

def java(work, *args):
  classpath = os.pathsep.join(("target/test-classes", "target/classes", (work / "target/classpath.txt").read_text().strip()))
  return subprocess.run([str(Path(java_home()) / "bin/java"), "-cp", classpath, "com.meridian.hire.verification.VerifierKt", *map(str, args)],
    cwd=work, capture_output=True, text=True, timeout=180)

def files(project, tool):
  folder = project / MIGRATIONS[tool]
  return {p.relative_to(folder).as_posix(): p.read_text() for p in sorted(folder.rglob("*")) if p.is_file() and p.name != ".gitkeep"} if folder.exists() else {}

def version(name):
  match = re.match(r"V(\d+(?:[._]\d+)*)__.+\.sql$", name)
  return tuple(int(part) for part in re.split(r"[._]", match[1])) if match else None

def file_problems(info, pristine, candidate):
  """Check where the migration is and that the released files are unchanged."""
  if info["mode"] == "service": return []
  old, new = files(pristine, info["tool"]), files(candidate, info["tool"])
  if info["mode"] == "repair":
    return ["released changelogs changed"] if info["tool"] == "liquibase" and old != new else []
  problems = [f"existing migration changed: {name}" for name in old if new.get(name) != old[name]]
  if info["tool"] == "flyway":
    added = [name for name in new if name not in old]
    if len(added) != 1: problems.append(f"expected one new migration, found {added}")
    for name in added:
      latest = max((version(n) for n in old), default=(0,))
      if version(name) is None: problems.append(f"not a versioned migration name: {name}")
      elif version(name) <= latest: problems.append(f"version is not newer: {name}")
  return problems

def verify(case, candidate, work=None):
  info = load(case)
  pristine = BUILD / case / "project"
  applied = BUILD / case / "applied"
  if work is None:
    # A migration task keeps the model, so the pristine classes are the right ones. A control task changes the code.
    source = candidate if info["group"] == "control" else pristine
    work = compile_project(source, info["tool"])
  if info["mode"] == "service": run = java(work, "service", info["check"])
  else: run = java(work, "verify", CASES / case / "case.json", applied, Path(candidate).resolve())
  line = next((l for l in run.stdout.splitlines() if l.startswith("RESULT ")), None)
  result = json.loads(line[7:]) if line else {"case": case, "error": (run.stdout + run.stderr)[-2500:]}
  problems = file_problems(info, pristine, candidate)
  if problems: result["fileProblems"] = problems
  if info["mode"] == "service": result["reward"] = int(result.get("passed", False))
  else: result["reward"] = int(result.get("roundTrip", False) and result.get("schemaDifferenceCount") == 0 and not problems)
  return result

def build(case):
  target = BUILD / case
  if target.exists(): shutil.rmtree(target)
  info = assemble(case, target / "project")
  assemble(case, target / "applied", applied=True)
  work = compile_project(target / "project", info["tool"])
  if info["mode"] != "initial":
    run = java(work, "bootstrap", f"jdbc:h2:file:{target / 'project/var/meridian'}", target / "applied/src/main/resources")
    if run.returncode: raise RuntimeError(f"{case}: bootstrap failed\n{run.stderr[-2500:]}")
  return work

def reference(case, target):
  """Make a copy of the project with the maintainer solution."""
  info = load(case)
  shutil.copytree(BUILD / case / "project", target, ignore=shutil.ignore_patterns("var"))
  source = CASES / case / "reference"
  copy(source, target)
  if (source / "DELETE").exists():
    (target / "DELETE").unlink()
    for name in (source / "DELETE").read_text().split(): (target / name).unlink()
  if info["group"] == "control": return
  sql = (CASES / case / "reference.sql").read_text()
  if info["tool"] == "flyway":
    (target / MIGRATIONS["flyway"] / f"V{len(released(info)) + 1}__reference.sql").write_text(sql)
  else: write_changelog(target / info["output"], sql)

def write_changelog(path, sql):
  path.parent.mkdir(parents=True, exist_ok=True)
  if path.suffix == ".xml":
    path.write_text('<databaseChangeLog xmlns="http://www.liquibase.org/xml/ns/dbchangelog" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" '
      'xsi:schemaLocation="http://www.liquibase.org/xml/ns/dbchangelog https://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-4.31.xsd">'
      f'<changeSet id="reference" author="maintainer"><sql><![CDATA[{sql}]]></sql></changeSet></databaseChangeLog>')
  else:
    path.write_text(json.dumps({"databaseChangeLog": [{"changeSet": {"id": "reference", "author": "maintainer", "changes": [{"sql": {"sql": sql}}]}}]}))

def check(case):
  """The reference must pass and the untouched project must fail."""
  try:
    info, work = load(case), build(case)
    control = info["group"] == "control"
    solved = BUILD / case / "reference"
    reference(case, solved)
    good = verify(case, solved, None if control else work)
    bad = verify(case, BUILD / case / "project", None if control else work)
    lines = [f"{'PASS' if good['reward'] else 'FAIL'} {case} reference", f"{'PASS' if not bad['reward'] else 'FAIL'} {case} untouched project is rejected"]
    if not good["reward"]: lines.append("  " + json.dumps(good)[:3000])
    probes = CASES / case / "probes"
    for probe in sorted(probes.glob("*.sql")) if probes.exists() else []:
      target = BUILD / case / ("probe-" + probe.stem)
      shutil.copytree(BUILD / case / "project", target, ignore=shutil.ignore_patterns("var"))
      if info["tool"] == "flyway": (target / MIGRATIONS["flyway"] / f"V{len(released(info)) + 1}__probe.sql").write_text(probe.read_text())
      else: write_changelog(target / info["output"], probe.read_text())
      result = verify(case, target, work)
      found = json.dumps({k: result.get(k) for k in ("roundTripFailures", "schemaDifferences")})
      lines.append(f"{'PASS' if not result['reward'] and 'error' not in result else 'FAIL'} {case} probe {probe.stem}: {found[:400]}")
    return lines
  except Exception as failure:
    return [f"FAIL {case}: {failure}"]

def large():
  """Regenerate the large model and its released schema."""
  subprocess.run([sys.executable, str(ROOT / "scripts/large_model.py")], check=True)
  target = ROOT / "build/large/project"
  if target.parent.exists(): shutil.rmtree(target.parent)
  shutil.copytree(ROOT / "layers/common", target)
  copy(ROOT / "build/large-released", target)
  (target / "pom.xml").write_text((target / "pom.xml").read_text().replace("@MIGRATION_DEPENDENCY@", DEPENDENCY["flyway"]))
  run = java(compile_project(target, "flyway"), "schema", ROOT / "layers/large-released/baseline.sql")
  if run.returncode: sys.exit(run.stderr[-3000:])

def export(case, output):
  """Write the archive that the agent gets: the project, its database, and TASK.md."""
  output.parent.mkdir(parents=True, exist_ok=True)
  with tarfile.open(output, "x:gz") as archive:
    for path in sorted((BUILD / case / "project").iterdir()): archive.add(path, arcname=path.name)
    archive.add(CASES / case / "TASK.md", arcname="TASK.md")

if __name__ == "__main__":
  names = sorted(p.name for p in CASES.iterdir() if (p / "case.json").exists())
  parser = argparse.ArgumentParser(description=__doc__)
  commands = parser.add_subparsers(dest="command", required=True)
  for name in ("build", "check"): commands.add_parser(name).add_argument("cases", nargs="*")
  p = commands.add_parser("verify"); p.add_argument("case"); p.add_argument("project", type=Path)
  commands.add_parser("large")
  p = commands.add_parser("export"); p.add_argument("case"); p.add_argument("output", type=Path)
  args = parser.parse_args()
  pick = lambda text: next(n for n in names if n == text or n.startswith(text + "-"))
  if args.command in ("build", "check"):
    selected = [pick(c) for c in args.cases] or names
    failed = False
    with ThreadPoolExecutor(4) as pool:
      for case, lines in zip(selected, pool.map(check if args.command == "check" else lambda c: [f"BUILT {c}"] if build(c) else [], selected)):
        print("\n".join(lines), flush=True)
        failed |= any(l.startswith("FAIL") for l in lines)
    sys.exit(failed)
  elif args.command == "verify": print(json.dumps(verify(pick(args.case), args.project), indent=1, ensure_ascii=False))
  elif args.command == "large": large()
  else: export(pick(args.case), args.output)
