# Database Migrations with Flyway

A small Spring Boot application demonstrating database versioning with Flyway and PostgreSQL. It creates a `users` table with a SQL migration, creates a `posts` table with a Java migration, and seeds an initial admin user after migrations complete.

## Requirements

- Java 17 or later
- PostgreSQL
- No separate Maven installation is needed; the project includes the Maven Wrapper.

## Configure PostgreSQL

The default JDBC URL targets a local PostgreSQL database named `flyway` on port `5432`. Create that database before starting the application, or set the connection properties for your environment. For example:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/flyway
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=your-password
```

Set credentials through your environment or another secrets manager rather than committing them to source control. The PostgreSQL server must be running and the configured database must exist.

## Run

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

By default, Flyway runs pending migrations during application startup. The configured `local` profile skips automatic migration; use another profile when you want startup migrations to run.

## Migrations and seeding

Flyway looks for migrations in `src/main/resources/db/migration` and the Java package `db.migration`:

| Version | File | Effect |
| --- | --- | --- |
| V1 | `src/main/resources/db/migration/V1__Users.sql` | Creates the `users` table with `id`, `email`, and `name` columns. |
| V2 | `src/main/java/db/migration/V2__Posts.java` | Creates the `posts` table with `id`, `author_id`, `post`, `created_at`, and `updated_at` columns. |

After a successful migration, the `FlywayDatabaseSeeder` callback inserts an `admin@example.com` user named `Admin` if that email is not already present. The seeder is idempotent for that email.

Add future migrations with the next version number and a descriptive name, for example `V3__Add_comments.sql`. Treat migrations already applied to shared or production databases as immutable; create a new versioned migration to make later schema changes. The application disables Flyway's `clean` operation and enables baseline-on-migrate.

## Build and test

```bash
./mvnw test
./mvnw package
```

The Spring application context connects to the configured PostgreSQL database, so PostgreSQL must be available when running the tests.
