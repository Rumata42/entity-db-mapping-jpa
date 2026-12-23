# Resolve the duplicate migration version

Two branches were merged, and both added a Flyway migration with version 4. The application no longer starts.
The demonstration database and production already have `V4__customer_vat_number.sql`. The depot migration has not run anywhere.
Fix the migrations so that existing databases and new databases both reach the schema of the entity model.
Do not change the entity model. Do not change the demonstration database.
