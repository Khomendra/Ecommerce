# Running Foundation Services

This milestone covers the first runnable infrastructure services:

- `ecommerce-discovery-server`
- `ecommerce-config-server`
- `ecommerce-api-gateway`

## Run Order

Start services in this order:

1. Discovery Server
2. Config Server
3. API Gateway

Why this order:

- Discovery Server must start first so services can register with Eureka.
- Config Server starts next and registers with Eureka.
- API Gateway starts after Discovery so it can resolve service names.

## Commands

From the project root:

```bash
mvn -pl ecommerce-discovery-server spring-boot:run
```

In another terminal:

```bash
mvn -pl ecommerce-config-server spring-boot:run
```

In another terminal:

```bash
mvn -pl ecommerce-api-gateway spring-boot:run
```

## Local URLs

| Service | URL |
| --- | --- |
| Discovery Server | `http://localhost:8761` |
| Config Server Health | `http://localhost:8888/actuator/health` |
| API Gateway Health | `http://localhost:8080/actuator/health` |
| Gateway Routes | `http://localhost:8080/actuator/gateway/routes` |

## Why This Should Work

The Discovery Server runs standalone and does not register with itself. Config Server and API Gateway both point to Eureka at `http://localhost:8761/eureka/`.

The gateway has route definitions for future business services using `lb://` service names. Those routes will work once the target services are running and registered in Eureka.

