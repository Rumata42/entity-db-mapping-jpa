# Release the order change

Prepare a Flyway migration for the pending changes of `com.meridian.hire.model.HireOrder` and `com.meridian.hire.model.HireLine` against the demonstration H2 database.
Include the new declared index.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Add it to `src/main/resources/db/migration` as the next versioned Flyway migration.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
