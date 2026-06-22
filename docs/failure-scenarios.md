# Failure Scenarios

## Duplicate payment attempt

Payment Service checks `idempotencyKey`. If a payment already exists, it publishes the existing result and does not create another charge.

## Payment failed

Payment Service emits `payment.failed`. Order Service cancels the order. Inventory Service releases reserved stock.

## Inventory rejected

Inventory Service emits `inventory.rejected`; Order Service cancels the order and Payment Service is not invoked.
