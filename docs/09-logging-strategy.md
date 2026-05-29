# Logging Strategy

## Goal

Every service should write useful logs to both console and a service-specific log file.

## Current Foundation Logs

| Service | Log File |
| --- | --- |
| Discovery Server | `ecommerce-discovery-server/logs/ecommerce-discovery-server.log` |
| Config Server | `ecommerce-config-server/logs/ecommerce-config-server.log` |
| API Gateway | `ecommerce-api-gateway/logs/ecommerce-api-gateway.log` |

## Why File Logs Are Needed

File logs help inspect:

- service startup
- incoming request flow
- downstream routing issues
- validation errors
- exceptions
- integration failures

## Lombok Logging

The project uses Lombok. Service classes can use:

```java
@Slf4j
```

Then log with:

```java
log.info("Order created: {}", orderId);
log.warn("Inventory is low for product: {}", productId);
log.error("Payment failed for order: {}", orderId, exception);
```

## Logging Rules

- Log business milestones at `info`.
- Log recoverable unusual conditions at `warn`.
- Log failures with exception details at `error`.
- Do not log passwords, access tokens, refresh tokens, card details, or secrets.
- Use placeholders `{}` instead of string concatenation.
- Include correlation IDs later when gateway filters are added.

