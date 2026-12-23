# Align the project schema

The demonstration H2 database has the previous release schema. The entity model has the next release mappings.
Prepare a Liquibase YAML changelog that brings the complete PUBLIC schema into line with the model.
Keep all existing rows and their values. Preserve other schemas and the history of the migration tool.

Save the result as `migrations/diff-project.yaml`.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
