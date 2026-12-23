ALTER TABLE hire_order ADD COLUMN internal_note VARCHAR(200);
ALTER TABLE hire_order ADD COLUMN pickup_note VARCHAR(200);
ALTER TABLE hire_order ADD COLUMN return_note VARCHAR(200);
UPDATE hire_order SET internal_note = 'Check credit first', pickup_note = 'Use gate 2', return_note = 'Leave keys at desk' WHERE id = 50;
