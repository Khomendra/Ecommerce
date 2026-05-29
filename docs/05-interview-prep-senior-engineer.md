# Ecommerce Project Interview Prep

This file prepares you to explain the ecommerce project like a Senior Software Engineer. Focus on business reasoning, system design tradeoffs, reliability, security, scalability, and implementation depth.

## 1. Why did you choose microservices for a single-vendor ecommerce project?

For a practice project, microservices help demonstrate service boundaries, distributed communication, independent deployment, event-driven workflows, service discovery, gateway routing, resilience, and observability. In a real small ecommerce business, a modular monolith may be simpler at the beginning. Here, microservices are chosen mainly to learn and showcase distributed system concepts.

Concepts used:

- Domain-driven service boundaries
- Independent deployability
- Distributed data ownership
- Service discovery
- API gateway
- Event-driven architecture

## 2. What are the main service boundaries?

The core services are Product, Inventory, Cart, Order, Payment, User, File, Notification, Auth, Gateway, Discovery, and Config.

Each service owns one business capability:

- Product Service owns product catalog data.
- Inventory Service owns stock quantity and stock reservation.
- Cart Service owns temporary customer cart data.
- Order Service owns checkout and order lifecycle.
- Payment Service owns payment state, using mock payment for free practice.
- Notification Service owns async customer/admin notifications.
- File Service owns product image storage using MinIO/S3 APIs.
- Auth is handled through OAuth2/OIDC and JWT.

The reason is to avoid one service becoming a shared database-backed God service.

## 3. Why use Spring Cloud Gateway?

The gateway gives the React frontend one backend entry point. It centralizes cross-cutting concerns such as routing, authentication checks, rate limiting, CORS, logging, and request correlation.

Without a gateway, the frontend would need to know every microservice URL, which increases coupling and makes security harder.

Concepts used:

- Edge service pattern
- Centralized routing
- JWT validation at the boundary
- Rate limiting
- CORS management

## 4. Why use Eureka?

Eureka allows services to register themselves and discover other services dynamically. This avoids hard-coded host and port dependencies between services.

In local development, it also makes the architecture closer to how production service discovery works.

Concepts used:

- Service registry
- Client-side discovery
- Dynamic service location

## 5. Why use Config Server?

Config Server centralizes configuration for all services. It helps separate environment-specific config from code.

Examples:

- database URLs
- Kafka bootstrap servers
- Redis host
- OAuth2 issuer URL
- service ports
- feature flags

This matters because microservices create many configuration points. Without a central strategy, configuration becomes inconsistent.

## 6. Why use OAuth2 and JWT?

OAuth2/OIDC is an industry-standard approach for authentication and authorization. JWT allows services and the gateway to verify user identity and roles without calling the auth provider for every request.

For free local practice, Keycloak is a strong choice because it supports OAuth2, OIDC, realms, clients, users, and roles.

Concepts used:

- OAuth2 authorization flows
- OpenID Connect identity token
- Access token
- JWT claims
- Role-based access control
- Resource server validation

## 7. Where should JWT validation happen?

JWT validation should happen at the API Gateway for edge-level protection. Internal services should also be capable of validating tokens for defense in depth, especially for sensitive operations.

For this project:

- Gateway validates incoming requests.
- Services can later use Spring Security Resource Server for service-level authorization.

## 8. Why use MySQL?

MySQL is used for transactional data where consistency matters, such as users, products, inventory, orders, and payment records.

It supports relational modeling, transactions, indexing, constraints, and query reliability.

Concepts used:

- ACID transactions
- relational data ownership
- indexing
- schema design
- service-owned database pattern

## 9. Should all services share one database?

For strict microservices, each service should own its own schema or database. Direct cross-service table access should be avoided.

For local practice, one MySQL container can host multiple databases:

- ecommerce_user_db
- ecommerce_product_db
- ecommerce_inventory_db
- ecommerce_order_db
- ecommerce_payment_db

This keeps local setup simpler while preserving ownership boundaries.

## 10. Why use Redis?

Redis is used for fast temporary data access. Cart data is a good fit because it changes frequently and does not always need full relational persistence before checkout.

Redis can also support:

- rate limiting
- token blocklist
- cache for product reads
- temporary OTP/session-like data

Concepts used:

- caching
- TTL
- fast key-value access
- distributed rate limiting

## 11. Why use Kafka?

Kafka decouples services for asynchronous workflows.

Example:

1. Order Service creates an order.
2. It publishes `order.created`.
3. Inventory Service consumes the event and reserves stock.
4. Payment Service processes payment.
5. Notification Service sends confirmation.

This prevents one request from becoming a long chain of synchronous calls.

Concepts used:

- event-driven architecture
- producer and consumer
- topic
- consumer group
- eventual consistency
- retry and dead-letter topic

## 12. What is eventual consistency in this project?

Eventual consistency means different services may not update at exactly the same time, but they will reach a consistent state through events.

For example, an order may initially be `CREATED`, then become `INVENTORY_RESERVED`, then `PAYMENT_COMPLETED`.

This is common in distributed systems because global transactions across services are expensive and fragile.

## 13. How will you handle failed order workflows?

Use a Saga-style workflow.

Example:

- If inventory reservation fails, mark order as `FAILED`.
- If payment fails after inventory reservation, release reserved inventory.
- If notification fails, do not fail the order; retry notification asynchronously.

Concepts used:

- Saga pattern
- compensating transaction
- retry
- dead-letter topic
- idempotency

## 14. What is idempotency and where is it needed?

Idempotency means the same operation can be safely retried without creating duplicate side effects.

Needed for:

- order creation
- payment confirmation
- Kafka consumers
- inventory reservation

Example: If `payment.completed` is consumed twice, the order should not be marked paid twice or duplicate notifications should not be sent.

## 15. Why use Resilience4j?

Resilience4j protects services from cascading failures.

Use cases:

- Circuit breaker when Inventory Service is unavailable.
- Retry for temporary failures.
- Timeout for slow service calls.
- Rate limiter for high traffic APIs.

Concepts used:

- circuit breaker
- retry
- timeout
- fallback
- bulkhead

## 16. Why use MinIO instead of AWS S3?

AWS S3 has a free tier but is still a cloud service with billing risk after limits. MinIO is free and S3-compatible, making it ideal for local practice.

The File Service can use AWS SDK S3 APIs against MinIO locally and switch to AWS S3 later by changing endpoint and credentials.

## 17. How will monitoring work?

Each Spring Boot service exposes Actuator endpoints. Prometheus scrapes metrics from those endpoints. Grafana visualizes service health, latency, memory, CPU, request count, and error rate.

Concepts used:

- health check
- metrics endpoint
- Prometheus scrape
- Grafana dashboard
- service observability

## 18. What should be tested?

Testing should cover:

- service layer business logic with JUnit and Mockito
- controller request validation
- repository behavior where needed
- Kafka producer/consumer behavior
- security rules
- API integration flows

Unit tests are not enough for microservices. Later, integration tests with Testcontainers can validate MySQL, Redis, and Kafka behavior.

## 19. How do you secure the system?

Security measures:

- OAuth2/OIDC login through Keycloak
- JWT validation at gateway
- role-based endpoint access
- HTTPS in production
- no secrets in Git
- input validation
- centralized exception handling
- CORS restricted to frontend origin
- rate limiting at gateway
- least-privilege service credentials

## 20. What would you improve for production?

Production improvements:

- Kubernetes instead of only Docker Compose
- managed database with backups
- centralized logging with ELK or Loki
- distributed tracing with OpenTelemetry
- API versioning
- contract testing
- CI/CD pipeline
- secrets manager
- blue-green or canary deployment
- stronger payment gateway integration

