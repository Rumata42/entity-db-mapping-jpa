# Fix the schema validation failure

The application starts with `spring.jpa.hibernate.ddl-auto=validate` in production and fails there:
`Schema-validation: missing column [service_interval] in table [machine]`.
The production schema is correct. The released changelogs created it, and other systems read it.
Fix the application so that validation passes and machines keep their stored service intervals.
