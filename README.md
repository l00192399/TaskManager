# TaskManager

A Java web application being developed for the DevOps CA. The project started as the Adder application created during class and will be developed into a simple task manager.

## Project status

The current application still contains the original Adder functionality and JUnit tests. Task management features and continuous integration are planned, not yet implemented.

## Planned features

- Create and view tasks.
- Edit and delete tasks.
- Mark tasks as completed.
- Set priorities and due dates.

## Technology stack

- Java 21
- Spring Boot 3.5.6
- Maven
- Thymeleaf
- JUnit 5

## Run locally

Install Java 21 and Maven, then run the following from the repository root:

```bash
mvn spring-boot:run
```

Open http://localhost:8080 in a browser.

## Testing

Run the current unit tests:

```bash
mvn test
```

Run the existing Adder test suite explicitly:

```bash
mvn -Dtest=AdderTestSuite test
```

## Branching strategy

This project uses GitHub Flow, with a single main branch and short-lived branches for individual changes.

- `main`: integrated version of the project.
- `feature/<issue-number>-<description>`: new functionality.
- `fix/<issue-number>-<description>`: bug fixes.
- `docs/<issue-number>-<description>`: documentation changes.
- `ci/<issue-number>-<description>`: automation changes.

### Development workflow

1. Create a GitHub issue describing the work and acceptance criteria.
2. Add the issue to the project board and move it to In Progress when work begins.
3. Create a branch from `main` for that issue.
4. Make focused changes and commits with descriptive messages.
5. Open a pull request targeting `main` and link the issue using `Closes #<issue-number>`.
6. Review the changes and run relevant tests and automated checks before merging.
7. Merge the pull request, close the issue and move it to Done.

Changes should not be committed directly to `main`. Each change should be reviewed through a pull request.

## Project board

[TaskManager GitHub Project](https://github.com/users/l00192399/projects/1/views/1)
