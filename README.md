# Microservices Lab - Event-Driven Architecture with Kafka (KRaft)

This project completes the lab with:
- API Gateway (`8080`)
- Order Service (`8081`) - publishes `OrderCreated` events
- Inventory Service (`8082`) - consumes `order-topic`
- Billing Service (`8083`) - consumes `order-topic`
- Kafka in KRaft mode (Docker, no ZooKeeper)

## Architecture

Client (Postman) -> API Gateway -> Order Service -> Kafka -> Inventory Service + Billing Service

## Prerequisites

- Java 17+
- Maven 3.9+
- Docker Desktop

## 1. Start Kafka (KRaft)

```bash
docker compose up -d
```

Verify:

```bash
docker ps
```

You should see container `kafka` up and port `9092` mapped.

## 2. Build all modules

From project root:

```bash
mvn clean package
```

## 3. Run microservices (4 terminals)

### Terminal 1 - Order Service

```bash
mvn -pl order-service spring-boot:run
```

### Terminal 2 - Inventory Service

```bash
mvn -pl inventory-service spring-boot:run
```

### Terminal 3 - Billing Service

```bash
mvn -pl billing-service spring-boot:run
```

### Terminal 4 - API Gateway

```bash
mvn -pl api-gateway spring-boot:run
```

## 4. Test with Postman

Request:

- Method: `POST`
- URL: `http://localhost:8080/orders`
- Headers: `Content-Type: application/json`
- Body:

```json
{
  "orderId": "ORD-1001",
  "item": "Laptop",
  "quantity": 1
}
```

Expected response:

```text
Order Created & Event Published
```

## 5. Verify event flow in logs

Order service log should include:
- `Order created and published`

Inventory service log should include:
- `Inventory updated for orderId=ORD-1001`

Billing service log should include:
- `Invoice generated for orderId=ORD-1001`

## Required Deliverables Checklist

- [x] 3 Working Microservices
- [x] Working API Gateway
- [x] Kafka running in KRaft mode (Dockerized)
- [x] Working Event Communication via Kafka
- [x] `docker-compose.yml`
- [ ] Screenshots of logs (capture while running)

## Stop everything

```bash
docker compose down
```
