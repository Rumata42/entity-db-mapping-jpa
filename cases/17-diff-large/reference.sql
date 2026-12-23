ALTER TABLE customer_address ADD COLUMN delivery_hint VARCHAR(160);
ALTER TABLE asset_meter ADD COLUMN calibrated_on DATE;
ALTER TABLE gate ADD COLUMN clearance_meters NUMERIC(6,2);
ALTER TABLE shipment ADD COLUMN seal_number VARCHAR(30);
ALTER TABLE report_run ADD COLUMN finished_at TIMESTAMP(6) WITH TIME ZONE;
ALTER TABLE tax_rate ADD COLUMN reverse_charge BOOLEAN;
ALTER TABLE supplier ALTER COLUMN approved_by VARCHAR(140);
ALTER TABLE work_order ALTER COLUMN description VARCHAR(560);
ALTER TABLE invoice ALTER COLUMN weight_kg NUMERIC(14,3);
ALTER TABLE driver ALTER COLUMN rate_percent DROP NOT NULL;
ALTER TABLE stock_item DROP COLUMN source_system;
ALTER TABLE damage_report ADD COLUMN technician_id BIGINT;
ALTER TABLE damage_report ADD FOREIGN KEY(technician_id) REFERENCES technician(id);
CREATE INDEX idx_audit_entry_lookup ON audit_entry(remarks, weight_kg);
ALTER TABLE carrier ADD COLUMN carrier_code VARCHAR(12);
ALTER TABLE carrier ADD CONSTRAINT uk_carrier_code UNIQUE(carrier_code);
CREATE TABLE driver_licence(id BIGINT NOT NULL PRIMARY KEY, version BIGINT NOT NULL, licence_class VARCHAR(10) NOT NULL,
  valid_until DATE NOT NULL, driver_id BIGINT NOT NULL, FOREIGN KEY(driver_id) REFERENCES driver(id));
