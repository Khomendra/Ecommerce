# Module Contracts

## Module Completion Checklist

Each backend module is complete only when it has:

- Clear responsibility documented.
- REST API contract documented.
- Request and response DTOs.
- Controller, service, repository, and mapper layers where applicable.
- Validation for incoming requests.
- Centralized exception handling.
- Unit tests with JUnit and Mockito.
- Basic manual API verification through Postman, curl, or frontend flow.
- Actuator health endpoint enabled.
- Docker configuration updated if the service needs local infrastructure.
- Git commit and push completed after verification.

## Recommended Package Layout

```text
com.khomendra.ecommerce.<module>
  config
  controller
  dto
    request
    response
  entity
  exception
  mapper
  repository
  service
    impl
```

## Why This Layout

This layout keeps the structure familiar to your Spring Boot experience while fitting microservices. Each service owns its own database tables and business logic. Shared code should stay small and live in `ecommerce-common` only when it is truly generic.

## Frontend And Backend Build Style

For JSP or FTL projects, building UI first often works because the UI is served by the same backend. With React and Spring Boot microservices, the frontend is separate, so API contracts must be designed earlier.

Recommended flow for each feature:

1. Define API contract and DTOs.
2. Implement backend controller, service, repository, and tests.
3. Manually verify APIs.
4. Implement React screen and API integration.
5. Manually verify the full UI flow.
6. Commit and push the completed feature slice.

