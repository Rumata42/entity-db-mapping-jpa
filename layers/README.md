# Meridian Hire

Meridian Hire manages rental assets, depots, customers, orders, and payments.
The project uses JDK 21, Kotlin 2.1.21, Spring Boot 3.5.7, Hibernate ORM 6.6, and H2 2.3.232.

## Build and run

```sh
./mvnw package
./mvnw spring-boot:run
```

The API listens on port 8091. Set `PORT` to use another port.

## Database

The project uses @TOOL@.
@DATABASE@
Set `HIRE_JDBC_URL` to run the application with a different database.
Hibernate does not create or change the schema. The entity model can be ahead of the released schema.
Released migrations are fixed. Add a new migration for each schema change.
