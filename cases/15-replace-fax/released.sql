ALTER TABLE customer ADD COLUMN fax_number VARCHAR(40);
UPDATE customer SET fax_number = '+49 30 5550100' WHERE id = 20;
