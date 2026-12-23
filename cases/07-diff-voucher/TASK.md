# Release voucher payments

The model has a new payment type, `com.meridian.hire.model.VoucherPayment`.
Prepare a Flyway migration for the pending changes of the `com.meridian.hire.model.Payment` hierarchy against the demonstration H2 database.
Release only this change. Other pending model changes belong to later releases.
Preserve every other table, constraint, index, sequence, and existing row.

Add it to `src/main/resources/db/migration` as the next versioned Flyway migration.
Do not change the entity model, the existing migrations, or the seed data.
Do not apply the migration to the demonstration database.
