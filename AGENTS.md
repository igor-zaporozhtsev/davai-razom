# Repository Guidelines

## Structure and Style

Davai Razom uses Java 25 and Spring Boot. Group code by feature under `src/main/java/ua/davairazom/`. Mirror packages in `src/test/java/`. Under `src/main/resources/`, keep settings in `application.yaml`, assets in `static/`, views in `templates/`, and Flyway migrations in `db/migration/`. Never edit applied migrations. Add the next version, e.g. `V1__create_events.sql`.

Indent Java and Gradle with tabs and YAML with two spaces. Use PascalCase classes, lowerCamelCase methods and fields, lowercase packages, and opening braces on the declaration line.

Use constructor injection and Java records for REST DTOs. Keep JPA entities internal. Prefer simple solutions, remove duplication, and avoid speculative abstractions. Justify new dependencies. Confirm significant architectural decisions and clarify missing business requirements before implementation.

## Local Development and Tests

Run the Gradle wrapper from the project root with Docker running for Testcontainers.

- `./gradlew bootTestRun` starts with disposable PostgreSQL.
- `./gradlew bootRun` uses your database. Set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` outside Git.
- `./gradlew test --tests '*ApplicationTests'` runs matching JUnit Jupiter tests.

Name classes `*Tests` and methods by behavior, e.g. `rejectsMissingTitle`. Cover success, edge cases, and failures. Import `TestcontainersConfiguration` for PostgreSQL integration tests. Never remove tests to make a build pass.

## Ticket and Git Workflow

1. Read the Notion ticket, linked documents, and dependencies. Move it from Backlog to In Progress.
2. Before coding, run `git fetch origin` and create a fresh branch, e.g. `git switch --no-track -c feature/DR-002-event-persistence origin/main`. Use `feature/`, `fix/`, or `refactor/`. Keep unrelated changes separate.
3. Make focused Conventional Commits, e.g. `feat(DR-002): persist events`. Sync with `git fetch origin` then `git rebase origin/main`. Never create merge commits or push directly to main.
4. Review the diff and run `./gradlew clean build`. Push the branch. After rebasing your published personal branch, verify remote changes before using `--force-with-lease`. Never force-push shared branches.
5. Open one PR per ticket targeting main. Link the ticket, describe behavior, checks, migrations, configuration, risks, and technical debt. Link the PR in Notion and select Code Review when available.
6. Require passing CI and explicit developer approval before using **Rebase and merge**. Mark acceptance criteria verified against evidence and set Completed only after integration.
