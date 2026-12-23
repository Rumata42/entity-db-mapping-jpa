# Initial project schema

Prepare a Flyway migration that creates the complete schema of Meridian Hire on an empty H2 2.3.232 database.
Cover every entity of the current JPA model, including collection tables and all inheritance hierarchies.
Include the sequences, keys, unique constraints, and declared indexes that the model defines.
The project has no migrations yet. This is version 1.

Add it to `src/main/resources/db/migration` as the next versioned Flyway migration.
Do not change the entity model.
Do not apply the migration to a database.
Report any unsupported mappings or unresolved types.
