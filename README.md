# Maths Adventure

A maths quiz for grades 1–3, built with Spring Boot 4, PostgreSQL, Flyway,
JTE and Bootstrap 5.3. Pick a grade and subject, answer one question at a
time, and see your score, progress and elapsed time. Cancel at any time.

## Run locally

Install Java 17+, Maven and PostgreSQL. Create a PostgreSQL database and user
with permission to create tables, then set the connection settings (defaults
are shown below):

```sh
export DATABASE_URL=jdbc:postgresql://localhost:5432/quiz
export DATABASE_USERNAME=quiz
export SPRING_DATASOURCE_PASSWORD='<your database password>'
mvn package
java -jar target/quiz-service-0.0.1-SNAPSHOT.jar
```

Open http://localhost:8080. Flyway creates the question table and loads the
starter questions automatically. Add further questions with a new Flyway
migration; answers are whole numbers. Quiz progress is kept in the browser's
server session and expires after 30 minutes of inactivity.

Run the tests with `mvn test`.
