# Fix the migration checksum failure

The application no longer starts against the demonstration database. Flyway reports a checksum mismatch for version 4.
A colleague edited `V4__customer_vat_number.sql` after its release, because VAT numbers can have 40 characters.
Every environment, including production, has the original version 4 with the shorter column. Nobody may repair the history of those databases by hand.
Fix the migrations so that existing databases and new databases both reach the schema of the entity model.
Do not change the entity model. Do not change the demonstration database.
