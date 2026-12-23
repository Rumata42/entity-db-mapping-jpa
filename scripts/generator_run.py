#!/usr/bin/env python3
"""Run the IDE generator on the migration tasks, without an agent solution.

prepare  assemble build/generator: one Maven project, one module and one data source for each task
verify   verify the generator outputs in build/generator/out
"""
from concurrent.futures import ThreadPoolExecutor
import json
from pathlib import Path
import shutil
import sys
import uuid

import dataset
from dataset import BUILD, CASES, MIGRATIONS, ROOT, load, released, verify

RUN = ROOT / "build/generator"
OUT = RUN / "out"
BASE_PACKAGE = "com.meridian.hire"
# The entities that the request of the task names. The other migration tasks use the Project scope.
ENTITIES = {
  "03-init-asset": ["Asset", "Machine", "Vehicle", "AssetInspection", "Tenant"],
  "04-init-policy": ["WarrantyPolicy"],
  "05-diff-depot-machine": ["Depot", "Machine"],
  "06-diff-order": ["HireOrder", "HireLine"],
  "07-diff-voucher": ["Payment", "CardPayment", "TransferPayment", "VoucherPayment"],
  "08-diff-label": ["Customer", "Label"],
  "10-rename-column": ["Customer"],
  "11-rename-subtype-column": ["Asset", "Vehicle"],
  "12-backfill-locale": ["Customer"],
  "13-convert-grade": ["AssetInspection"],
  "14-rename-table": ["AssetInspection"],
  "15-replace-fax": ["Customer"],
  "16-ambiguous-rename": ["HireOrder"],
}
PROMPT = """Прогони MCP-инструмент generate_liquibase_changelog по списку ниже.
Это проверка инструмента. Не пиши миграции вручную, не исправляй вывод, не применяй его к БД и не меняй файлы модулей.

Подготовка:
1. Вызови get_project_modules и list_database_connections. Нужны 17 модулей и 13 подключений с именами из списка.
   Если чего-то не хватает, остановись и сообщи.
2. Проверь через list_database_schemas, что у каждого подключения схема PUBLIC загружена (isIntrospected).
   Если нет, вызови introspect_schema. Если схемы всё равно нет, остановись и попроси сделать Refresh в IDE.

Вызовы. Вместо <id:ИМЯ> подставь ID подключения с этим именем. persistenceUnitName не передавай.

%s

Каждый результат сохрани без изменений в out/ под указанным именем.
Если в ответе есть outputFile, скопируй этот файл. Иначе сохрани content. Если content пустой, создай пустой файл.
Если вызов вернул ошибку, не меняй аргументы, запиши текст ошибки и переходи к следующему.

В конце сохрани в out/summary.md и покажи таблицу: файл, contentLength, changeSetCount, unknownTypes, текст ошибки.
"""

def package(case):
  """The generator searches the whole IDE project by class name, so each module needs its own package."""
  return f"com.meridian.t{case[:2]}.hire"

def tasks():
  return sorted(p.name for p in CASES.iterdir() if (p / "case.json").exists() and load(p.name)["group"] != "control")

def output_name(info):
  return info["id"] + (".sql" if info["tool"] == "flyway" else Path(info["output"]).suffix)

def prepare():
  # Keep .idea and the databases: the IDE can have the project open with loaded database models.
  if OUT.exists() and any(OUT.iterdir()):
    OUT.rename(RUN / f"out-run{len(list(RUN.glob('out-run*'))) + 1}")
  OUT.mkdir(parents=True, exist_ok=True)
  sources, calls = [], []
  for case in tasks():
    info = load(case)
    module = RUN / case
    if (module / "src").exists(): shutil.rmtree(module / "src")
    skipped = ["*.trace.db", ".mvn", "mvnw*", "target"] + (["var"] if (module / "var").exists() else [])
    shutil.copytree(BUILD / case / "project", module, ignore=shutil.ignore_patterns(*skipped), dirs_exist_ok=True)
    for source in module.glob("src/**/*.kt"):
      source.write_text(source.read_text().replace(BASE_PACKAGE, package(case)))
    pom = module / "pom.xml"
    pom.write_text(pom.read_text().replace("<artifactId>hire</artifactId>", f"<artifactId>{case}</artifactId>", 1))
    arguments = [f"--moduleName {case}"]
    if info["mode"] == "initial": arguments.append("--databaseType h2")
    else:
      arguments.append(f"--connectionId '<id:{case}>'")
      sources.append(f'    <data-source source="LOCAL" name="{case}" uuid="{uuid.uuid5(uuid.NAMESPACE_URL, case)}">\n'
        "      <driver-ref>h2.unified</driver-ref>\n      <jdbc-driver>org.h2.Driver</jdbc-driver>\n"
        f"      <jdbc-url>jdbc:h2:file:$PROJECT_DIR$/{case}/var/meridian;AUTO_SERVER=TRUE;IFEXISTS=TRUE;USER=sa</jdbc-url>\n"
        "      <working-dir>$ProjectFileDir$</working-dir>\n    </data-source>\n")
    if case in ENTITIES:
      arguments.append(f"--diffScope SelectedEntities --entityNames '{json.dumps([f"{package(case)}.model.{e}" for e in ENTITIES[case]])}'")
    else: arguments.append("--diffScope Project")
    tool_format = "flyway" if info["tool"] == "flyway" else Path(info["output"]).suffix[1:]
    calls.append(f"{output_name(info)}\ngenerate_liquibase_changelog {' '.join(arguments)} --format {tool_format}")
  modules = "".join(f"    <module>{case}</module>\n" for case in tasks())
  (RUN / "pom.xml").write_text('<project xmlns="http://maven.apache.org/POM/4.0.0">\n  <modelVersion>4.0.0</modelVersion>\n'
    "  <groupId>com.meridian</groupId>\n  <artifactId>generator-run</artifactId>\n  <version>1</version>\n  <packaging>pom</packaging>\n"
    f"  <modules>\n{modules}  </modules>\n</project>\n")
  (RUN / ".idea").mkdir(exist_ok=True)
  data_sources = RUN / ".idea/dataSources.xml"
  if not data_sources.exists(): data_sources.write_text('<?xml version="1.0" encoding="UTF-8"?>\n<project version="4">\n'
    '  <component name="DataSourceManagerImpl" format="xml" multifile-model="true">\n' + "".join(sources) + "  </component>\n</project>\n")
  (RUN / "PROMPT.md").write_text(PROMPT % "\n\n".join(calls))
  print(f"{len(tasks())} modules, {len(sources)} data sources: {RUN}")

def check(case, folder):
  info = load(case)
  source = folder / output_name(info)
  if not source.exists(): return case, {"error": "no output"}
  candidate = BUILD / case / "generated"
  if candidate.exists(): shutil.rmtree(candidate)
  shutil.copytree(BUILD / case / "project", candidate, ignore=shutil.ignore_patterns("var"))
  target = candidate / (info["output"] or f"{MIGRATIONS['flyway']}/V{len(released(info)) + 1}__generated.sql")
  target.parent.mkdir(parents=True, exist_ok=True)
  shutil.copy2(source, target)
  try: return case, verify(case, candidate, BUILD / case / "project.work")
  except Exception as failure: return case, {"error": str(failure)}

def verify_all(folder):
  with ThreadPoolExecutor(4) as pool:
    results = dict(pool.map(lambda case: check(case, folder), tasks()))
  (folder / "results.json").write_text(json.dumps(results, indent=1, ensure_ascii=False))
  for case, result in results.items():
    print(f"{case:26} reward={result.get('reward', 0)} roundTrip={result.get('roundTrip')} differences={result.get('schemaDifferenceCount')}"
          + (f" {result['error'][:200]!r}" if "error" in result else ""))

if __name__ == "__main__":
  if sys.argv[1:] == ["prepare"]: prepare()
  elif sys.argv[1:2] == ["verify"]: verify_all(Path(sys.argv[2]) if len(sys.argv) > 2 else OUT)
  else: sys.exit(__doc__)
