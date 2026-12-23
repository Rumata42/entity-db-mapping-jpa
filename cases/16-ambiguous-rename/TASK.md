# Release the order instructions

Orders get clearer texts for the driver. The pickup note is now called the collection instructions, and the return note is now called the drop-off instructions.
The internal note is retired, and its texts must not appear anywhere else. Dispatchers get a new comment field, which starts empty.
Prepare a Flyway migration for the pending changes of `com.meridian.hire.model.HireOrder` against the demonstration H2 database.
Include the new declared index.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Add it to `src/main/resources/db/migration` as the next versioned Flyway migration.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
