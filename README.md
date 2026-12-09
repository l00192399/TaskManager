# TaskManager

A lightweight web application for creating, organising and tracking everyday tasks.

## Features

- Create, view, edit and delete tasks.
- Track task completion.
- Assign Low, Medium or High priorities.
- Set optional due dates.
- Validate user input.

## Technology Stack

- Java 21
- Spring Boot
- Maven
- Thymeleaf
- JUnit 5
- GitHub Actions

## Getting Started

### Requirements

- Java 21 or compatible newer JDK
- Maven

### Run the application

`mvn spring-boot:run`

Open http://localhost:8080

## Testing

Run all automated tests:

`mvn test`

Run the Task test suite:

`mvn "-Dtest=TaskTestSuite" test`

## Branching Strategy

The project follows GitHub Flow.

- `main` — stable application version.
- `feature/` — new features.
- `fix/` — bug fixes.
- `docs/` — documentation updates.

Changes are tracked through GitHub issues, developed on separate branches, reviewed through pull requests and tested before merging.

## Continuous Integration

GitHub Actions automatically builds the application and runs unit tests on pushes and pull requests.

## Security

- CodeQL performs automated source code analysis.
- Dependabot monitors dependencies for known vulnerabilities.

## Project Management

Development tasks and progress are tracked using GitHub Projects.

[Project Board](https://github.com/users/l00192399/projects/1/views/1)

## Current Limitations

Tasks are stored in memory and are not retained after restarting the application.