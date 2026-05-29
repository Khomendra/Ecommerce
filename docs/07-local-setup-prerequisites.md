# Local Setup Prerequisites

## Required Tools

Install these before running the full project locally:

- JDK 17
- Maven 3.9 or Maven Wrapper
- Docker Desktop
- Git
- Node.js LTS
- npm

## Current Verification Note

During initial skeleton verification, the project folder was created successfully, but Maven was not available on PATH.

Command attempted:

```bash
mvn -version
```

Result:

```text
mvn is not recognized as the name of a cmdlet, function, script file, or operable program
```

## Why Maven Is Needed

Maven will be used to:

- build all Spring Boot modules
- run JUnit and Mockito tests
- manage backend dependencies
- package services for Docker

## Recommended Fix

Install Maven and confirm:

```bash
mvn -version
```

After Maven is available, run this from the project root:

```bash
mvn clean test
```

