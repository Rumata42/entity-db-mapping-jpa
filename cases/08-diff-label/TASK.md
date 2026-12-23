# Release customer labels

Prepare a Liquibase XML changelog for the pending changes of `com.meridian.hire.model.Customer` and the new entity `com.meridian.hire.model.Label` against the demonstration H2 database.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Save the result as `migrations/diff-label.xml`.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
