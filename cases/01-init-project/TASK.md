# Initial project schema

Prepare a Liquibase YAML changelog that creates the complete schema of Meridian Hire on an empty H2 2.3.232 database.
Cover every entity of the current JPA model, including collection tables and all inheritance hierarchies.
Include the sequences, keys, unique constraints, and declared indexes that the model defines.

Save the result as `migrations/init-project.yaml`.
Do not change the entity model.
Do not apply the migration to a database.
Report any unsupported mappings or unresolved types.
