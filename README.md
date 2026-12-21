# Task Management API

A REST API for managing tasks, built with **Java 21** and **Spring Boot 3**. I wrote it by hand, one step at a time, to learn how a Spring Boot backend works from the inside: controllers, JPA entities, repositories and the database underneath.

> Learning project. Each commit is one step, so the history shows how the API grew from an in-memory list to a database-backed service.

## What it does

| Method | Endpoint | What it returns |
| --- | --- | --- |
| GET | `/api/v1/tasks` | All tasks |
| GET | `/api/v1/tasks/{id}` | One task, or `404 Not Found` |
| POST | `/api/v1/tasks` | The created task with `201 Created` |
| PUT | `/api/v1/tasks/{id}` | The updated task, or `404 Not Found` |
| DELETE | `/api/v1/tasks/{id}` | An empty response, or `404 Not Found` |
| GET | `/api/v1/tasks/completed/{true or false}` | Tasks filtered by status |
| GET | `/api/v1/tasks/search?title=...` | Tasks whose title contains the text (case-insensitive) |

A task has an `id`, a required `title`, a `description`, a `completed` flag and a `createdAt` timestamp that is set automatically when the task is first saved.

## Tech stack

- Java 21, Spring Boot 3
- Spring Web for the REST controller
- Spring Data JPA with Hibernate
- H2 in-memory database, with the H2 console for checking the data
- Maven (wrapper included)

## Run it

```bash
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080`. Try it:

```bash
curl -X POST http://localhost:8080/api/v1/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn JPA","description":"My first database-backed task"}'

curl http://localhost:8080/api/v1/tasks
curl -i http://localhost:8080/api/v1/tasks/999   # 404 Not Found
```

The H2 console is enabled, so you can open it in the browser and run `SELECT * FROM tasks;` to see what was saved.

## How it grew, commit by commit

1. **Spring Boot 3 project:** generated the project and pushed the first version.
2. **Basic CRUD in memory:** the controller kept tasks in an `ArrayList`, so I could learn routing, `@PathVariable` and `@RequestBody` before adding a database.
3. **JPA entity and H2:** turned `Task` into an `@Entity`, made `title` required with `@Column(nullable = false)` and set `createdAt` automatically when a task is saved.
4. **Spring Data JPA repository:** replaced the list with `TaskRepository`, injected through the constructor.
5. **Correct HTTP responses:** `ResponseEntity` with `201 Created` for POST and `404 Not Found` when a task doesn't exist.
6. **Custom queries:** `findByCompleted` and `findByTitleContainingIgnoreCase`, written only as method names.

The old in-memory code is still visible as comments in `TaskController`, so the before and after sit side by side.

## What I learned

- The three layers of a backend: the controller handles HTTP, the business logic decides, and the repository talks to the database.
- Dependency injection: the controller receives the repository it needs instead of creating it.
- Why `.equals()` and not `==` when comparing `Long` objects.
- The difference between `boolean` (never null) and `Boolean` (can be null).
- How Spring Data JPA turns a method name into a SQL query.
- Writing small, clear commits with conventional messages (`feat:`, `docs:`).

## Next steps

- [ ] Request and response DTOs, so the API doesn't expose the entity directly
- [ ] Bean Validation (`@Valid`, `@NotBlank`) with a `400 Bad Request` for invalid input
- [ ] A service layer between the controller and the repository
- [ ] A global exception handler with consistent error responses
- [ ] Tests with JUnit and MockMvc
- [ ] PostgreSQL with Flyway migrations, and Docker Compose to run it in one command
