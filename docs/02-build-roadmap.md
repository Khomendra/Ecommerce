# Build Roadmap

## Phase 1: Foundation

| Step | Deliverable | Why |
| --- | --- | --- |
| 1 | Multi-module Maven skeleton | Keeps backend services organized under one parent project |
| 2 | Discovery Server | Enables service registration and discovery |
| 3 | API Gateway | Provides one entry point for frontend and auth enforcement |
| 4 | Config Server | Centralizes configuration and supports future environments |

## Phase 2: Security

| Step | Deliverable | Why |
| --- | --- | --- |
| 1 | Keycloak local setup | Free OAuth2/OIDC identity provider |
| 2 | Gateway JWT validation | Secures service traffic from the edge |
| 3 | Role model | Supports admin and customer flows |

## Phase 3: Core Commerce

| Step | Deliverable | Why |
| --- | --- | --- |
| 1 | Product Service | Product catalog is needed before cart and order |
| 2 | User Service | Stores customer profile and addresses |
| 3 | Cart Service | Lets customers prepare purchases |
| 4 | Inventory Service | Prevents selling unavailable stock |
| 5 | Order Service | Owns checkout and order lifecycle |
| 6 | Payment Service | Adds mock payment handling without paid providers |

## Phase 4: Async and Storage

| Step | Deliverable | Why |
| --- | --- | --- |
| 1 | Kafka order events | Decouples order, inventory, payment, and notification workflows |
| 2 | Notification Service | Processes async communication events |
| 3 | File Service with MinIO | Handles product image storage locally |

## Phase 5: Frontend

| Step | Deliverable | Why |
| --- | --- | --- |
| 1 | React app shell | Establishes routing, layout, and API client |
| 2 | Product screens | First customer-facing feature |
| 3 | Cart and checkout screens | Completes main ecommerce path |
| 4 | Admin screens | Supports product and inventory management |

## Phase 6: Quality and Operations

| Step | Deliverable | Why |
| --- | --- | --- |
| 1 | JUnit and Mockito tests | Validates service-level behavior |
| 2 | Docker Compose | Runs full local system consistently |
| 3 | Actuator metrics | Exposes health and metrics |
| 4 | Prometheus and Grafana | Monitors the running system |

