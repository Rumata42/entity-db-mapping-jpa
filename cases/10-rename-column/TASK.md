# Release the billing email change

The customer field `contactEmail` is now `billingEmail`. It has the same meaning, and existing customers keep their addresses.
Prepare a Liquibase YAML changelog for the pending changes of `com.meridian.hire.model.Customer` against the demonstration H2 database.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Save the result as `migrations/rename-column.yaml`.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
