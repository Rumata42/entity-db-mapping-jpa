# Release the depot and machine changes

Prepare a Liquibase YAML changelog for the pending changes of these entities against the demonstration H2 database:

- `com.meridian.hire.model.Depot`
- `com.meridian.hire.model.Machine`, with the changes of its parent `Asset`
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Save the result as `migrations/diff-depot-machine.yaml`.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
