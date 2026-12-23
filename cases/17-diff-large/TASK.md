# Align the project schema

The demonstration H2 database has the previous release schema. The entity model has the next release mappings.
Prepare a Flyway migration that brings the complete PUBLIC schema into line with the model.
Remove columns that the model no longer has. Keep all other rows and values, and preserve the history of the migration tool.

Add it to `src/main/resources/db/migration` as the next versioned Flyway migration.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
