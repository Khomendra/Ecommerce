# Ecommerce Platform

Practice ecommerce project using React, Spring Boot microservices, MySQL, Redis, Kafka, OAuth2/JWT, MinIO/S3-compatible storage, Docker, Eureka, Spring Cloud Gateway, Resilience4j, Actuator, Prometheus, and Grafana.

## Goal

Build a single-vendor ecommerce system with production-style architecture while keeping the implementation scope suitable for learning and portfolio practice.

## Build Approach

We will build module-wise using vertical slices:

1. Create service skeleton and shared infrastructure.
2. Implement one business service at a time.
3. Add API contracts, tests, and manual verification for that service.
4. Connect the React UI for that feature.
5. Commit and push after each completed module or meaningful milestone.

This is similar to the JSP/FTL workflow of UI, JavaScript, API, tests, and manual testing, but with React and microservices the API contract becomes more important because frontend and backend run as separate applications.

## Initial Services

| Module | Purpose |
| --- | --- |
| `ecommerce-common` | Shared constants, exception models, DTO helpers, and reusable utilities |
| `ecommerce-config-server` | Centralized configuration for services |
| `ecommerce-discovery-server` | Eureka service registry |
| `ecommerce-api-gateway` | Single entry point for frontend traffic and cross-cutting filters |
| `ecommerce-auth-service` | Authentication integration, JWT support, and role handling |
| `ecommerce-user-service` | Customer profile and address management |
| `ecommerce-product-service` | Product, category, and product image metadata |
| `ecommerce-inventory-service` | Stock availability and reservation |
| `ecommerce-cart-service` | Shopping cart APIs backed by Redis |
| `ecommerce-order-service` | Order creation and order state management |
| `ecommerce-payment-service` | Free mock payment flow for practice |
| `ecommerce-notification-service` | Kafka-based notification processing |
| `ecommerce-file-service` | Product image upload/download using MinIO locally and AWS S3 later |
| `ecommerce-ai-service` | Future Gen AI features |

## Local Free Third-Party Choices

| Need | Tool | Reason |
| --- | --- | --- |
| OAuth2/OIDC | Keycloak | Free, standard OAuth2/OIDC provider, avoids insecure custom auth for practice |
| S3-compatible storage | MinIO | Free local replacement for AWS S3 with similar APIs |
| Messaging | Kafka | Common production messaging platform for async ecommerce workflows |
| Cache | Redis | Fast cart/session/rate-limit cache |
| Monitoring | Prometheus + Grafana | Free local metrics collection and dashboards |

## Current Status

Phase 1: project skeleton and architecture documentation.

