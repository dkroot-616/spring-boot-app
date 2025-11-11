# Order Lifecycle (DynamoDB Single Table Design)

This is a Spring Boot + AWS DynamoDB example showing **Single Table Design** with **Async Enhanced Client** and **Transactional Writes**.

## 🚀 Run with Docker

```bash
mvn clean package -DskipTests
docker compose -f docker/docker-compose.yml up --build
```

Then open [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## 🧠 DynamoDB Design

| PK | SK | Description       |
|----|----|-------------------|
| 200caeb6-908d-45ad-bfe8-c20096d88774 | orderDetails | Order header info |
| 200caeb6-908d-45ad-bfe8-c20096d88774 | Shipping#s-1 | Shipping info     |
| 200caeb6-908d-45ad-bfe8-c20096d88774 | Seller#se-1 | Seller info       |
| 200caeb6-908d-45ad-bfe8-c20096d88774 | PAYMENT#123 | Payment info      |
| 200caeb6-908d-45ad-bfe8-c20096d88774 | Payment#p-1 | Return info       |

## 🧩 Example API Usage (cURL)

### Create order details:
```bash
curl -X POST http://localhost:8080/api/orders/200caeb6-908d-45ad-bfe8-c20096d88774/orderDetails -H "Content-Type: application/json" \
 -d '{"customerName":"Alice","orderTotal":199.99,"billingAddress":"123 Main","shippingAddress":"456 Park","status":"PLACED"}'
```

### Add shipping:
```bash
curl -X POST http://localhost:8080/api/orders/200caeb6-908d-45ad-bfe8-c20096d88774/shipping -H "Content-Type: application/json" \
 -d '{"shippingId":"s-1","carrier":"UPS","trackingNumber":"1Z999","shippingStatus":"IN_TRANSIT","deliveryDate":"2025-11-15"}'
```

### Transact write (atomic add payment + shipping):
The `OrderService` demonstrates use of **TransactWriteItems** to atomically insert payment and shipping records.
```bash
curl -X POST http://localhost:8080/api/orders/200caeb6-908d-45ad-bfe8-c20096d88774/transact -H "Content-Type: application/json" \
 -d '{"shipping":{"shippingId":"s-2","carrier":"FedEx","trackingNumber":"F123","shippingStatus":"PENDING"},"payment":{"paymentId":"p-2","paymentMethod":"CARD","amount":199.99,"status":"AUTHORIZED"}}'
```

### Get snapshot:
```bash
curl http://localhost:8080/api/orders/200caeb6-908d-45ad-bfe8-c20096d88774/snapshot
```

### Notes:
- Watch DynamoDB 400KB item limit.
- This is a demo; authentication and production hardening are omitted.