# Event-Driven E-Commerce Checkout System

> Portfolio-grade checkout platform demonstrating Java 17, Spring Boot microservices, Kafka event streaming, Saga choreography, idempotent payment safety, MySQL, Redis, Docker, Kubernetes, load testing, observability, and a premium fintech-style Next.js UI.

## Final project name

**Event-Driven E-Commerce Checkout System**

## 2-line pitch

A resilient checkout platform that coordinates orders, inventory, payments, and notifications through Kafka events and Saga-based state transitions.  
Built for FAANG/Amazon-style resume evaluation: idempotency, retry safety, compensating transactions, observability, load testing, and polished product UI.

## Architecture overview

```mermaid
flowchart LR
  U[User] --> FE[Next.js Frontend]
  FE --> GW[API Gateway]
  GW --> OS[Order Service]
  GW --> IS[Inventory Service]
  OS -->|order.created| K[(Kafka)]
  K --> IS
  IS -->|inventory.reserved / rejected| K
  K --> PS[Payment Service]
  PS -->|payment.completed / failed| K
  K --> OS
  K --> NS[Notification Service]
  OS --> ODB[(MySQL orderdb)]
  IS --> IDB[(MySQL inventorydb)]
  PS --> PDB[(MySQL paymentdb)]
  NS --> NDB[(MySQL notificationdb)]
  OS --> R[(Redis)]
  PS --> R
  OS --> OBS[Actuator / Prometheus / Grafana]
  IS --> OBS
  PS --> OBS
  NS --> OBS
```

## Folder structure

```text
event-driven-checkout-system/
  backend/
    pom.xml
    common/
    api-gateway/
    order-service/
    inventory-service/
    payment-service/
    notification-service/
  frontend/
  infrastructure/
    docker-compose.yml
    mysql/init.sql
    kafka/topics.sh
    kubernetes/
    jenkins/Jenkinsfile
  load-tests/jmeter/checkout-load-test.jmx
  docs/
  .github/workflows/ci.yml
```

## Backend implementation plan

1. API Gateway routes all UI calls and propagates `X-Correlation-Id`.
2. Order Service accepts `POST /api/checkout`, enforces idempotency, creates order, stores items, and publishes `order.created`.
3. Inventory Service consumes `order.created`, reserves stock, and emits `inventory.reserved` or `inventory.rejected`.
4. Payment Service consumes `inventory.reserved`, blocks duplicate charges with `idempotencyKey`, mocks charge result, and emits `payment.completed` or `payment.failed`.
5. Order Service consumes final outcomes and marks order `CONFIRMED` or `CANCELLED`.
6. Inventory Service releases stock on `payment.failed`.
7. Notification Service logs confirmation/cancellation notifications.

## Frontend implementation plan

- Next.js + TypeScript + Tailwind CSS.
- Pages: Landing, Product Catalog, Cart, Checkout, Order Status, Admin/Observability.
- Premium fintech UI: dark mode, minimal gradients, dashboard cards, lifecycle stepper, service health, event timeline.

## Database schema

Tables included in `infrastructure/mysql/init.sql`:

- `products`
- `orders`
- `order_items`
- `payments`
- `inventory_reservations`
- `outbox_events`
- `order_events`
- `notification_logs`

## Kafka event contracts

| Topic | Producer | Consumer |
|---|---|---|
| `order.created` | Order Service | Inventory Service |
| `inventory.reserved` | Inventory Service | Payment Service, Order Service |
| `inventory.rejected` | Inventory Service | Order Service |
| `payment.completed` | Payment Service | Order Service |
| `payment.failed` | Payment Service | Order Service, Inventory Service |
| `order.confirmed` | Order Service | Notification Service |
| `order.cancelled` | Order Service | Notification Service |
| `notification.sent` | Notification Service | Admin/observability |

Event payload:

```json
{
  "eventId": "uuid",
  "eventType": "order.created",
  "orderId": "ord_123",
  "userId": "user_123",
  "correlationId": "corr_123",
  "idempotencyKey": "idem_123",
  "amount": 258.00,
  "items": [{ "productId": "prod_1", "quantity": 2, "price": 129.00 }],
  "metadata": {},
  "occurredAt": "2026-06-22T00:00:00Z"
}
```

## API contracts

### Products

```http
GET /api/products
GET /api/products/{id}
```

### Checkout

```http
POST /api/checkout
Idempotency-Key: unique-client-generated-key
X-Correlation-Id: optional-correlation-id
Content-Type: application/json
```

```json
{
  "userId": "user_123",
  "items": [{ "productId": "prod_1", "quantity": 2 }],
  "paymentMethod": { "type": "CARD", "last4": "4242" },
  "idempotencyKey": "unique-client-generated-key"
}
```

### Orders and Admin

```http
GET /api/orders/{orderId}
GET /api/orders/{orderId}/events
GET /api/admin/metrics
GET /api/admin/orders
GET /api/admin/events
GET /api/admin/service-health
```

## UI design system

- Deep navy/black base.
- Electric blue and muted violet accents.
- White/silver trust surfaces.
- Rounded dashboard cards.
- High contrast, professional spacing, semantic forms, responsive layout.
- No copied logos or brand assets.

## Testing plan

- Unit tests for order creation.
- Unit tests for inventory reservation.
- Unit tests for payment idempotency.
- Integration-test scaffold for end-to-end checkout.
- Failure tests for payment decline and duplicate idempotency key.
- JMeter plan for 10K checkout attempts/hour and duplicate retries.

## Deployment plan

### Local Docker

```bash
cd infrastructure
docker compose up --build
```

Open:

- Frontend: http://localhost:3000
- API Gateway: http://localhost:8080
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3001

### Backend tests

```bash
cd backend
mvn clean test
```

### Kubernetes

```bash
kubectl apply -f infrastructure/kubernetes/
```

## Resume bullets

- Architected a Java 17/Spring Boot event-driven checkout platform across Order, Inventory, Payment, Notification, and API Gateway services.
- Implemented Kafka-based Saga choreography with compensating inventory release on payment failure to maintain distributed consistency.
- Built idempotent checkout and payment flows using unique idempotency keys to prevent duplicate charges during retries.
- Designed Kafka event contracts for order, inventory, payment, cancellation, confirmation, and notification lifecycle events.
- Added Docker Compose, Kubernetes manifests, CI pipelines, MySQL schemas, seed data, JMeter load tests, and observability-ready actuator endpoints.
- Delivered a premium Next.js + TypeScript fintech dashboard with product catalog, cart, checkout, lifecycle tracking, and admin monitoring.

## LinkedIn/GitHub project description

Built an Event-Driven E-Commerce Checkout System with Java, Spring Boot, Kafka, MySQL, Redis, Docker, Kubernetes, and Next.js. The project demonstrates microservices, Saga pattern, idempotent payment safety, retry handling, compensating transactions, admin observability, and load testing for 50K+ orders/day.

## Tradeoffs

- Mock payment processor is used instead of real PSP integration to avoid sensitive payment handling.
- Kafka choreography keeps services independent; a workflow engine can be added later for complex enterprise orchestration.
- Local setup uses one MySQL container with separate databases for developer convenience.
