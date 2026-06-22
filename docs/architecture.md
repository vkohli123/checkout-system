# Architecture

The checkout flow uses event-driven Saga choreography. Order Service starts the Saga by publishing `order.created`. Inventory Service reserves stock and publishes an outcome. Payment Service processes the mock payment after reservation and publishes the final payment result. Order Service finalizes the order and Notification Service logs a mock message.

```mermaid
sequenceDiagram
  participant UI
  participant GW as API Gateway
  participant OS as Order Service
  participant K as Kafka
  participant IS as Inventory Service
  participant PS as Payment Service
  participant NS as Notification Service
  UI->>GW: POST /api/checkout
  GW->>OS: forward
  OS->>K: order.created
  K->>IS: consume
  IS->>K: inventory.reserved
  K->>PS: consume
  PS->>K: payment.completed
  K->>OS: consume
  OS->>K: order.confirmed
  K->>NS: notify
```
