# Release the passenger capacity change

A vehicle now records its passenger capacity under that name. The model previously called the same number the seat count.
Prepare a Flyway migration for the pending changes of `com.meridian.hire.model.Vehicle` and its parent `Asset` against the demonstration H2 database.
Existing vehicles keep their numbers.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Add it to `src/main/resources/db/migration` as the next versioned Flyway migration.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
