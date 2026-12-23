# Rename the inspection table

Asset inspections move to the table name `inspection_record`. They remain the same records.
Prepare a Flyway migration for the pending changes of `com.meridian.hire.model.AssetInspection` against the demonstration H2 database.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Add it to `src/main/resources/db/migration` as the next versioned Flyway migration.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
