# System Overview

## Architecture

The application is a single-vendor ecommerce platform built with a React frontend and Spring Boot microservices backend.

```text
React UI
   |
   v
Spring Cloud Gateway
   |
   +--> Auth Service / Keycloak
   +--> User Service
   +--> Product Service
   +--> Inventory Service
   +--> Cart Service
   +--> Order Service
   +--> Payment Service
   +--> File Service
   +--> Notification Service

Shared infrastructure:
Eureka, Config Server, MySQL, Redis, Kafka, MinIO, Prometheus, Grafana
```

## Why This Design

- The gateway gives the frontend one backend entry point.
- Eureka allows services to discover each other without hard-coded host names.
- Config Server centralizes environment-specific properties.
- MySQL stores transactional business data.
- Redis stores temporary high-speed data such as carts and rate-limit counters.
- Kafka decouples long-running or async workflows such as order notifications.
- MinIO gives free local S3-compatible storage.
- Actuator, Prometheus, and Grafana make service health and metrics visible.

## Main User Flow

1. Customer logs in through OAuth2/OIDC.
2. Customer browses products through the gateway.
3. Customer adds products to cart.
4. Customer places an order.
5. Order Service validates inventory and creates the order.
6. Payment Service performs a mock payment.
7. Kafka events notify inventory and notification services.
8. Customer sees final order status.

