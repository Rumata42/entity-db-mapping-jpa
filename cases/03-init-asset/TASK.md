# Initial asset schema

Prepare a Liquibase XML changelog for `com.meridian.hire.model.Asset` with both its subtypes and for `com.meridian.hire.model.AssetInspection`.
The target is an empty H2 2.3.232 database. An asset refers to a tenant, so include `com.meridian.hire.model.Tenant`.
Include the identifier sequence. Do not include other entities.

Save the result as `migrations/init-asset.xml`.
Do not change the entity model.
Do not apply the migration to a database.
Report any unsupported mappings or unresolved types.
