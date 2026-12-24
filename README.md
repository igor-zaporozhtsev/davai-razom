# Davai Razom

Spring Boot 4.2.1 application using Java 25, Gradle 9.9.4, PostgreSQL and Flyway.

## Run locally

Select JDK 25 and start Docker. On macOS, select the JDK with
`export JAVA_HOME=$(/usr/libexec/java_home -v 25)`.

Run `./gradlew bootTestRun` to launch the application with a temporary
PostgreSQL container. The first run downloads dependencies and the database
image. Data is discarded when the container is removed.

In a second terminal, check application health with
`curl -fsS http://localhost:8080/actuator/health`. Expect a status of `UP`.
Stop the application with Ctrl+C.

To use an existing development database, set `SPRING_DATASOURCE_URL`
(for example, `jdbc:postgresql://localhost:5432/davai_razom`),
`SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` in your
environment and run `./gradlew bootRun`. Keep credentials out of source control.

## Verify changes

Run `./gradlew clean build` with Docker running. The context test uses
Testcontainers. Find the test report in `build/reports/tests/test/index.html`
and the application JAR in `build/libs/`.
