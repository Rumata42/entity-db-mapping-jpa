ALTER TABLE asset_inspection ADD COLUMN grade VARCHAR(1);
INSERT INTO asset_inspection(asset_id, inspection_number, passed) VALUES (31, 2, true);
UPDATE asset_inspection SET grade = 'A' WHERE asset_id = 30 AND inspection_number = 1;
UPDATE asset_inspection SET grade = 'C' WHERE asset_id = 31 AND inspection_number = 1;
UPDATE asset_inspection SET grade = 'B' WHERE asset_id = 31 AND inspection_number = 2;
ALTER TABLE asset_inspection ALTER COLUMN grade SET NOT NULL;
