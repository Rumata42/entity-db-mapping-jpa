#!/usr/bin/env python3
"""Generate the large model of case 17: the released variant and the current variant with pending changes."""
import json
from pathlib import Path
import random
import sys

ROOT = Path(__file__).resolve().parents[1]
PACKAGE = "src/main/kotlin/com/meridian/hire/model"
AREAS = {
  "party": "Tenant Country Region City Customer CustomerContact CustomerAddress CustomerNote Supplier SupplierContact",
  "fleet": "AssetCategory AssetModel Asset AssetPhoto AssetMeter MeterReading Attachment AttachmentKit Inspection InspectionFinding",
  "depot": "Depot DepotBay DepotShift DepotHoliday StockLocation StockItem StockMovement StockCount CountLine Gate",
  "hire": "Reservation ReservationLine HireOrder HireLine OrderNote HireExtension Handover HandoverPhoto ReturnReceipt DamageReport",
  "billing": "PriceList PriceEntry Discount TaxRate Invoice InvoiceLine CreditNote Payment PaymentAllocation Reminder",
  "service": "Workshop Technician Certificate ServicePlan ServiceTask WorkOrder WorkOrderTask SparePart PartUsage WarrantyClaim",
  "transport": "Carrier Driver Truck Trailer Route RouteStop Shipment ShipmentItem TollCharge FuelReceipt",
  "admin": "UserAccount UserRole RoleGrant AuditEntry ApiClient WebhookTarget WebhookDelivery ReportTemplate ReportRun ImportJob",
}
FIELDS = [
  ("reference", "string", 40), ("title", "string", 120), ("description", "string", 500), ("status", "string", 20),
  ("quantity", "int", None), ("priority", "int", None), ("totalAmount", "decimal", (14, 2)), ("weightKg", "decimal", (10, 3)),
  ("active", "boolean", None), ("startsOn", "date", None), ("recordedAt", "instant", None), ("remarks", "string", 200),
  ("sourceSystem", "string", 30), ("approvedBy", "string", 80), ("sequenceNumber", "int", None), ("ratePercent", "decimal", (5, 2)),
]
KOTLIN = {"string": ("String", '""'), "int": ("Int", "0"), "decimal": ("BigDecimal", "BigDecimal.ZERO"),
          "boolean": ("Boolean", "false"), "date": ("LocalDate", "LocalDate.EPOCH"), "instant": ("Instant", "Instant.EPOCH")}

def snake(name):
  return "".join(("_" + c.lower()) if c.isupper() and i else c.lower() for i, c in enumerate(name))

def build():
  rng = random.Random(1717)
  names, model = [], {}
  for area, words in AREAS.items():
    for name in words.split():
      fields = [dict(name=n, kind=k, size=s, nullable=rng.random() < 0.45) for n, k, s in rng.sample(FIELDS, rng.randint(4, 8))]
      if name == "Depot":
        fields = [dict(name="depotCode", kind="string", size=40, nullable=False), dict(name="name", kind="string", size=100, nullable=False)]
      nearby = names[-8:]
      targets = rng.sample(nearby, min(len(nearby), rng.randint(1, 2))) if nearby else []
      if name != "Tenant" and "Tenant" not in targets and rng.random() < 0.5 or name == "Depot":
        targets.append("Tenant")
      refs = [dict(name=t[0].lower() + t[1:], target=t, nullable=rng.random() < 0.3) for t in dict.fromkeys(targets)]
      model[name] = dict(area=area, table=snake(name), fields=fields, refs=refs, unique=[], indexes=[])
      names.append(name)
  return model

def pending(model):
  """Apply the pending changes in place. Return the reference SQL."""
  sql = []
  def field(entity, name): return next(f for f in model[entity]["fields"] if f["name"] == name)
  def first(entity, test): return next(f for f in model[entity]["fields"] if test(f))
  def add(entity, name, kind, size, ddl):
    model[entity]["fields"].append(dict(name=name, kind=kind, size=size, nullable=True))
    sql.append(f"ALTER TABLE {model[entity]['table']} ADD COLUMN {snake(name)} {ddl};")
  add("CustomerAddress", "deliveryHint", "string", 160, "VARCHAR(160)")
  add("AssetMeter", "calibratedOn", "date", None, "DATE")
  add("Gate", "clearanceMeters", "decimal", (6, 2), "NUMERIC(6,2)")
  add("Shipment", "sealNumber", "string", 30, "VARCHAR(30)")
  add("ReportRun", "finishedAt", "instant", None, "TIMESTAMP(6) WITH TIME ZONE")
  add("TaxRate", "reverseCharge", "boolean", None, "BOOLEAN")
  for entity in ("Supplier", "WorkOrder"):
    f = first(entity, lambda f: f["kind"] == "string"); f["size"] += 60
    sql.append(f"ALTER TABLE {model[entity]['table']} ALTER COLUMN {snake(f['name'])} VARCHAR({f['size']});")
  entity = next(n for n in ("Invoice", "InvoiceLine", "CreditNote", "PriceEntry", "Discount") if any(f["kind"] == "decimal" for f in model[n]["fields"]))
  f = first(entity, lambda f: f["kind"] == "decimal"); p, s = f["size"]; f["size"] = (p + 4, s)
  sql.append(f"ALTER TABLE {model[entity]['table']} ALTER COLUMN {snake(f['name'])} NUMERIC({p + 4},{s});")
  entity = next(n for n in ("Driver", "Truck", "Trailer", "Route") if any(not f["nullable"] for f in model[n]["fields"]))
  f = first(entity, lambda f: not f["nullable"]); f["nullable"] = True
  sql.append(f"ALTER TABLE {model[entity]['table']} ALTER COLUMN {snake(f['name'])} DROP NOT NULL;")
  entity = next(n for n in ("StockItem", "StockMovement", "StockCount") if len(model[n]["fields"]) > 4)
  f = model[entity]["fields"].pop()
  sql.append(f"ALTER TABLE {model[entity]['table']} DROP COLUMN {snake(f['name'])};")
  model["DamageReport"]["refs"].append(dict(name="technician", target="Technician", nullable=True))
  sql.append("ALTER TABLE damage_report ADD COLUMN technician_id BIGINT;")
  sql.append("ALTER TABLE damage_report ADD FOREIGN KEY(technician_id) REFERENCES technician(id);")
  f = model["AuditEntry"]["fields"][0]; g = model["AuditEntry"]["fields"][1]
  model["AuditEntry"]["indexes"].append([snake(f["name"]), snake(g["name"])])
  sql.append(f"CREATE INDEX idx_audit_entry_lookup ON audit_entry({snake(f['name'])}, {snake(g['name'])});")
  model["Carrier"]["fields"].append(dict(name="carrierCode", kind="string", size=12, nullable=True))
  model["Carrier"]["unique"].append(["carrier_code"])
  sql.append("ALTER TABLE carrier ADD COLUMN carrier_code VARCHAR(12);")
  sql.append("ALTER TABLE carrier ADD CONSTRAINT uk_carrier_code UNIQUE(carrier_code);")
  model["DriverLicence"] = dict(area="transport", table="driver_licence", unique=[], indexes=[],
    fields=[dict(name="licenceClass", kind="string", size=10, nullable=False), dict(name="validUntil", kind="date", size=None, nullable=False)],
    refs=[dict(name="driver", target="Driver", nullable=False)])
  sql.append("CREATE TABLE driver_licence(id BIGINT NOT NULL PRIMARY KEY, version BIGINT NOT NULL, licence_class VARCHAR(10) NOT NULL,\n"
             "  valid_until DATE NOT NULL, driver_id BIGINT NOT NULL, FOREIGN KEY(driver_id) REFERENCES driver(id));")
  return "\n".join(sql) + "\n"

def emit(name, e):
  imports = {"jakarta.persistence.Column", "jakarta.persistence.Entity", "jakarta.persistence.Table", "com.meridian.hire.model.RecordBase"}
  table = f'name = "{e["table"]}"'
  if e["unique"]:
    imports.add("jakarta.persistence.UniqueConstraint")
    table += ", uniqueConstraints = [" + ", ".join(f'UniqueConstraint(name = "uk_{"_".join(c)}", columnNames = [{", ".join(chr(34) + x + chr(34) for x in c)}])' for c in e["unique"]) + "]"
  if e["indexes"]:
    imports.add("jakarta.persistence.Index")
    table += ", indexes = [" + ", ".join(f'Index(name = "idx_{e["table"]}_lookup", columnList = "{",".join(c)}")' for c in e["indexes"]) + "]"
  body = []
  for r in e["refs"]:
    imports |= {"jakarta.persistence.FetchType", "jakarta.persistence.JoinColumn", "jakarta.persistence.ManyToOne"}
    imports.add(f"com.meridian.hire.model.{MODEL[r['target']]['area']}.{r['target']}")
    if r["nullable"]:
      body.append(f'  @ManyToOne(fetch = FetchType.LAZY)\n  @JoinColumn(name = "{snake(r["name"])}_id")\n  var {r["name"]}: {r["target"]}? = null\n')
    else:
      body.append(f'  @ManyToOne(fetch = FetchType.LAZY, optional = false)\n  @JoinColumn(name = "{snake(r["name"])}_id", nullable = false)\n  lateinit var {r["name"]}: {r["target"]}\n')
  for f in e["fields"]:
    kind, default = KOTLIN[f["kind"]]
    if f["kind"] == "decimal": imports.add("java.math.BigDecimal")
    if f["kind"] == "date": imports.add("java.time.LocalDate")
    if f["kind"] == "instant": imports.add("java.time.Instant")
    args = [f'name = "{snake(f["name"])}"']
    if not f["nullable"]: args.append("nullable = false")
    if f["kind"] == "string": args.append(f'length = {f["size"]}')
    if f["kind"] == "decimal": args.append(f'precision = {f["size"][0]}, scale = {f["size"][1]}')
    body.append(f'  @Column({", ".join(args)})\n  var {f["name"]}: {kind}{"? = null" if f["nullable"] else " = " + default}\n')
  own = f"com.meridian.hire.model.{e['area']}."
  lines = sorted(i for i in imports if not (i.startswith(own) and "." not in i[len(own):]))
  return f"package com.meridian.hire.model.{e['area']}\n\n" + "\n".join("import " + i for i in lines) + f"\n\n@Entity\n@Table({table})\nclass {name} : RecordBase() {{\n" + "\n".join(body) + "}\n"

def write(target, model):
  global MODEL
  MODEL = model
  base = (ROOT / "layers/model" / PACKAGE / "RecordBase.kt").read_text()
  (target / PACKAGE).mkdir(parents=True, exist_ok=True)
  (target / PACKAGE / "RecordBase.kt").write_text(base)
  for name, e in model.items():
    path = target / PACKAGE / e["area"] / (name + ".kt")
    path.parent.mkdir(exist_ok=True)
    path.write_text(emit(name, e))

def seed(model):
  """One row for each released table, so that data loss is visible."""
  value = {"string": lambda f, i: f"'{('S' + str(i) + '-' + f['name'])[:f['size']]}'", "int": lambda f, i: str(i % 90 + 1), "decimal": lambda f, i: "12.34",
           "boolean": lambda f, i: "TRUE", "date": lambda f, i: "DATE '2026-03-01'", "instant": lambda f, i: "TIMESTAMP WITH TIME ZONE '2026-03-01 08:00:00+00'"}
  ids = {n: 100 + i for i, n in enumerate(model)}
  rows = []
  for name, e in model.items():
    cols = ["id", "version"] + [snake(r["name"]) + "_id" for r in e["refs"]] + [snake(f["name"]) for f in e["fields"]]
    vals = [str(ids[name]), "0"] + [str(ids[r["target"]]) for r in e["refs"]] + [value[f["kind"]](f, ids[name]) for f in e["fields"]]
    rows.append(f"INSERT INTO {e['table']}({', '.join(cols)}) VALUES ({', '.join(vals)});")
  return "\n".join(rows) + "\nALTER SEQUENCE record_ids RESTART WITH 1000;\n"

if __name__ == "__main__":
  model = build()
  write(ROOT / "build/large-released", model)
  (ROOT / "layers/large-released").mkdir(parents=True, exist_ok=True)
  (ROOT / "layers/large-released/seed.sql").write_text(seed(model))
  reference = pending(model)
  write(ROOT / "layers/large", model)
  case = ROOT / "cases/17-diff-large"
  case.mkdir(parents=True, exist_ok=True)
  (case / "reference.sql").write_text(reference)
  print(len(model), "entities;", reference.count(";"), "reference statements")
