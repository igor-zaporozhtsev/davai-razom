# Repository Guidelines

## Project Structure

Davai Razom is a single-module Spring Boot application targeting Java 25. Keep application code under `src/main/java/ua/davairazom/`, alongside the entry point `DavaiRazomApplication`. Mirror this package structure in `src/test/java/`.

Under `src/main/resources/`, use `application.yaml` for shared settings, `static/` for public assets, and `templates/` for views. Put Flyway SQL migrations in `db/migration/`. Use the next available version and a descriptive name such as `V1__create_events.sql`. Add a new migration for changes to an existing database schema.

## Build and Local Development

Use the Gradle wrapper from the project root. Start Docker or another Testcontainers-compatible runtime before running the full test suite or build.

- `./gradlew bootTestRun` starts the application through `TestDavaiRazomApplication` with a disposable PostgreSQL container.
- `./gradlew bootRun` starts the application with your configured database. Set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` in your environment. Keep credentials out of version control.
- `./gradlew test` runs the JUnit Platform suite.
- `./gradlew build` compiles the application, runs checks, and writes JARs to `build/libs/`.

## Coding Style

Follow the existing Java and Gradle files. Indent with tabs and place opening braces on the declaration line. Use two spaces per YAML level. Use PascalCase for Java classes, lowerCamelCase for methods and fields, and lowercase package names. No formatter or linter is configured in `build.gradle`.

## Testing

Use JUnit Jupiter and name test classes `*Tests`. Give test methods descriptive names such as `rejectsMissingTitle`. For full Spring Boot tests that need PostgreSQL, follow `DavaiRazomApplicationTests` and import `TestcontainersConfiguration` with `@Import`.

Run a single class with `./gradlew test --tests 'ua.davairazom.DavaiRazomApplicationTests'`. Cover changed behavior and failure cases. The build sets no minimum coverage percentage.

## Commits and Pull Requests

Use short, imperative commit subjects such as `Validate event titles`. Keep each commit focused on one change. In pull requests, explain the behavior change, link relevant issues, list checks run, and highlight any migration or configuration steps.
