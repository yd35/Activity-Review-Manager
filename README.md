# Activity Review Manager

This repository contains an academic project: a Java CLI management system for tourism/activity operators. It supports creating and searching operators, adding activities, recording public, private, and expert reviews, uploading expert review image references, resolving reviews, and ranking top activities by location based on review data.

## Features

- Create and search tourism/activity operators.
- Add activities under registered operators.
- Record public, private, and expert reviews.
- Store image references for expert reviews.
- Resolve reviews that need follow-up.
- Rank top activities by location using review ratings.

## Tech Stack

- Java
- Maven
- Maven Wrapper
- JUnit 4

## Commands

Run tests:

```bash
./mvnw clean test
```

Run the application:

```bash
./mvnw clean compile exec:java@run
```

On Windows:

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd clean compile exec:java@run
```

## Local Configuration

`codestyle.config` is a local-only course tooling configuration file. It is ignored by Git and must not be committed or shared publicly.

## License

No license is currently provided because this is coursework based on starter/template material.
