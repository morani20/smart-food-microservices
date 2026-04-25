# Smart Food Ordering Microservices System

**Student:** Mohamed Rani Mohamed Abu Saada
**Student ID:** 120231584

A simple, professional microservices system for food ordering, built with **Spring Boot 3** and **REST APIs**. Two independent services communicate over HTTP/JSON.

---

## Architecture

```
┌──────────┐         POST /orders          ┌────────────────┐         GET /products/{id}         ┌──────────────────┐
│  Client  │ ─────────────────────────────▶│  Order Service │ ─────────────────────────────────▶│ Product Service  │
│ (curl,   │                                │   (port 8082)  │◀─────────────────────────────────│   (port 8081)    │
│ Postman) │◀───────── 201 Created ─────────│                │           ProductDto              │                  │
└──────────┘                                └────────────────┘                                    └──────────────────┘
```

- **Product Service** owns the product catalog. It exposes read-only endpoints over REST.
- **Order Service** owns orders. When an order is created it calls the Product Service to look up the product, computes `totalPrice = price × quantity`, and saves the order in memory.

The two services are independently deployable and have separate ports, packages, and storage.

---

## Project Structure

```
smart-food-system/
├── product-service/          # Spring Boot app on port 8081
│   ├── pom.xml
│   ├── README.md
│   └── src/main/java/com/smartfood/product/
│       ├── ProductServiceApplication.java
│       ├── controller/   (ProductController, HealthController)
│       ├── service/      (ProductService)
│       ├── repository/   (ProductRepository)
│       ├── model/        (Product)
│       ├── dto/          (ProductDto)
│       └── exception/    (ProductNotFoundException, ErrorResponse, GlobalExceptionHandler)
│
├── order-service/            # Spring Boot app on port 8082
│   ├── pom.xml
│   ├── README.md
│   └── src/main/java/com/smartfood/order/
│       ├── OrderServiceApplication.java
│       ├── controller/   (OrderController, HealthController)
│       ├── service/      (OrderService)
│       ├── client/       (ProductClient)
│       ├── repository/   (OrderRepository)
│       ├── model/        (Order)
│       ├── dto/          (OrderRequestDto, OrderResponseDto, ProductDto)
│       └── exception/    (ProductNotFoundException, ErrorResponse, GlobalExceptionHandler)
│
└── README.md
```

---

## Tech Stack

| Layer            | Technology                                    |
| ---------------- | --------------------------------------------- |
| Language         | Java 17                                       |
| Framework        | Spring Boot 3.1.5 (`spring-boot-starter-web`) |
| Validation       | Jakarta Validation (`spring-boot-starter-validation`) |
| Build tool       | Maven 3.8+                                    |
| Communication    | REST + JSON                                   |
| HTTP client      | `RestTemplate`                                |
| Storage          | In-memory (`ConcurrentHashMap`)               |
| Logging          | SLF4J                                         |

---

## Ports

| Service          | Port |
| ---------------- | ---- |
| Product Service  | 8081 |
| Order Service    | 8082 |

The Order Service reads its upstream URL from `application.properties`:

```properties
product.service.url=${PRODUCT_SERVICE_URL:http://localhost:8081}
```

You can override it with an environment variable, e.g.
`PRODUCT_SERVICE_URL=http://product-host:8081`.

---

## How to Run Locally

Requires **JDK 17+** and **Maven 3.8+**.

Open two terminals.

### Terminal 1 — Product Service

```bash
cd smart-food-system/product-service
mvn clean install
mvn spring-boot:run
```

### Terminal 2 — Order Service

```bash
cd smart-food-system/order-service
mvn clean install
mvn spring-boot:run
```

Both services will print `Started ... in X seconds` once ready.

---

## API Reference

### Product Service (`http://localhost:8081`)

| Method | Path             | Description           |
| ------ | ---------------- | --------------------- |
| GET    | `/products`      | List all products     |
| GET    | `/products/{id}` | Get one product by id |
| GET    | `/health`        | Health check          |

### Order Service (`http://localhost:8082`)

| Method | Path      | Description                  |
| ------ | --------- | ---------------------------- |
| POST   | `/orders` | Create an order              |
| GET    | `/orders` | List all orders              |
| GET    | `/health` | Health check                 |

---

## Example API Calls

```bash
# 1. List products
curl http://localhost:8081/products

# 2. Get one product
curl http://localhost:8081/products/1

# 3. Create an order (Burger × 2)
curl -X POST http://localhost:8082/orders \
     -H "Content-Type: application/json" \
     -d '{"productId":"1","quantity":2}'

# 4. List all orders
curl http://localhost:8082/orders

# 5. Health checks
curl http://localhost:8081/health
curl http://localhost:8082/health
```

### Sample successful order response

```json
{
  "orderId": "101",
  "productId": "1",
  "productName": "Burger",
  "quantity": 2,
  "totalPrice": 20.0
}
```

### Sample error response (validation failure)

```json
{
  "timestamp": "2026-04-25T10:11:12.345",
  "status": 400,
  "message": "productId: productId must not be null or empty; quantity: quantity must be greater than 0",
  "path": "/orders"
}
```

### Sample error response (product not found)

```json
{
  "timestamp": "2026-04-25T10:11:12.345",
  "status": 404,
  "message": "Product not found: 999",
  "path": "/orders"
}
```

---

## Seed Data (Product Service)

| id | name   | price |
| -- | ------ | ----- |
| 1  | Burger | 10.0  |
| 2  | Pizza  | 25.0  |
| 3  | Pasta  | 15.0  |
| 4  | Salad  | 8.0   |
| 5  | Soda   | 3.0   |

---

## Professional Features

- **Layered architecture:** `controller` → `service` → `repository`, with thin controllers.
- **DTO layer:** API contracts are decoupled from internal models.
- **Validation:** Jakarta Validation annotations on the order request, returning HTTP 400 with a clean JSON body.
- **Global exception handling:** `@ControllerAdvice` returns a consistent error envelope (`timestamp`, `status`, `message`, `path`) for 400 / 404 / 502 / 500.
- **Logging:** SLF4J logging on incoming requests, outgoing REST calls, and errors.
- **Externalized configuration:** Upstream URL is configurable via `application.properties` and environment variables.
- **Health endpoints:** `/health` on both services for monitoring.

---

## Future Improvements

- Replace REST with gRPC or GraphQL
- Replace in-memory store with PostgreSQL or MongoDB
- Add service discovery (Consul / Eureka)
- Add an API Gateway in front of both services
- Add containerization (Docker / docker-compose)
