# E-Commerce Microservices Platform (Java 17, Spring Boot 3)

Monorepo with `auth`, `catalog`, `order` services. Applies SOLID and GoF patterns (Singleton, Factory, Builder). Includes CI, Docker Compose, Flyway, Swagger, Prometheus, and Grafana.

## Quickstart

- Prereqs: Docker, Docker Compose, JDK 17, Gradle/Wrapper
- Build:

```bash
make build
```

- Run stack (DBs, Kafka, Redis, services, Prometheus, Grafana):

```bash
make up
```

- Swagger UIs:
- Auth: http://localhost:8081/swagger-ui.html
- Catalog: http://localhost:8082/swagger-ui.html
- Order: http://localhost:8083/swagger-ui.html

- Metrics:
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000 (admin/admin)

## Services

- Auth
  - Endpoints: `/auth/register`, `/auth/login`, `/auth/refresh`
  - Singleton: `TokenProvider` (enum singleton)
  - Factory: `PasswordEncoderFactory`
- Catalog
  - Entities: Product, Category, Inventory
  - Endpoints: `/products` CRUD+search, `/inventory/{sku}`
  - Factory: `ProductFactory`
- Order
  - Entities: Order, OrderItem
  - Endpoints: `/orders`, `/orders/{id}/pay`, `/orders/{id}/ship`, `/orders/{id}/cancel`
  - Builder: `OrderBuilder`
  - Factory: PaymentStrategyFactory, ShippingStrategyFactory
  - Kafka topics: `order.created`, `order.paid`, `order.cancelled`, `order.shipped`

## Security

- JWT-based. Pass `Authorization: Bearer <accessToken>` to protected endpoints.
- Services validate with shared `security.jwt.secret` env var.

## Local Infra

- Postgres (catalog:5433, orders:5434), Redis (6379), Kafka (9092), Prometheus (9090), Grafana (3000)

## Tests & Coverage

```bash
make test
```

JaCoCo reports at `services/<svc>/build/reports/jacoco/test/html`.

## Extensibility

- Add Inventory/Cart service by copying service module template and wiring DB + controllers.

## Troubleshooting

- If services fail to start, ensure ports are free and run `make down` then `make up`.
- Update `JWT_SECRET` in environments for production.

# E-Commerce-Microservices-Platform
