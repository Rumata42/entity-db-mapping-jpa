ALTER TABLE customer ADD COLUMN vat_number VARCHAR(20);
UPDATE customer SET vat_number = 'DE811000020' WHERE id = 20;
