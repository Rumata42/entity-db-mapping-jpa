# Store inspection grades as numbers

Inspection grades change from letters to numbers. Grade A becomes 1, grade B becomes 2, and grade C becomes 3.
Prepare a Liquibase YAML changelog for the pending changes of `com.meridian.hire.model.AssetInspection` against the demonstration H2 database.
Convert the existing grades.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Save the result as `migrations/convert-grade.yaml`.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
