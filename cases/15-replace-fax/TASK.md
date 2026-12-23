# Replace fax numbers with mobile numbers

Meridian Hire no longer keeps customer fax numbers. Customers can now give a mobile number instead.
Prepare a Liquibase XML changelog for the pending changes of `com.meridian.hire.model.Customer` against the demonstration H2 database.
The stored fax numbers are obsolete.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Save the result as `migrations/replace-fax.xml`.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
