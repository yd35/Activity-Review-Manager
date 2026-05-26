# Activity Review Manager

Activity Review Manager is an academic Java CLI project for managing tourism operators, activities, and reviews. The system supports operator search, activity registration, multiple review types, review follow-up, and location-based activity ranking.

The project focuses on organising related data through clear object-oriented structure while handling different review workflows from the command line.

## Features

- Creates and searches tourism/activity operators
- Adds activities under registered operators
- Records public, private, and expert reviews
- Stores image references for expert reviews
- Resolves reviews that require follow-up
- Ranks top activities by location using review ratings

## Tech Stack

- Java
- Maven / Maven Wrapper
- JUnit 4

## Commands

Run the application:

```bash
./mvnw clean compile exec:java@run
```

Run tests:

```bash
./mvnw clean test
```

On Windows, use `mvnw.cmd` instead of `./mvnw`:

```powershell
.\mvnw.cmd clean compile exec:java@run
.\mvnw.cmd clean test
```

## Local Configuration

`codestyle.config` is a local-only configuration file used for course tooling. It is ignored by Git and should not be committed or shared publicly.

## License

No open-source license is currently provided for this repository.

This project is shared publicly for portfolio and educational viewing purposes only. It includes academic project structure and starter/template material, so please do not copy, redistribute, or reuse the code without permission.
