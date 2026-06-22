# API Contracts

Base URL: `http://localhost:8080`

## POST /api/checkout

```json
{
  "userId": "user_123",
  "items": [{ "productId": "prod_1", "quantity": 2 }],
  "paymentMethod": { "type": "CARD", "last4": "4242" },
  "idempotencyKey": "checkout-user-123-001"
}
```

Use `last4 = "0000"` to simulate payment failure.

## GET /api/products

Returns product catalog from Inventory Service.

## GET /api/orders/{orderId}

Returns order and status.

## GET /api/orders/{orderId}/events

Returns lifecycle event timeline.

## Admin

- `GET /api/admin/metrics`
- `GET /api/admin/orders`
- `GET /api/admin/events`
- `GET /api/admin/service-health`
