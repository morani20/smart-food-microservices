# Order Service

Spring Boot microservice that creates and stores food orders. It calls the **Product Service** over REST to look up product details and calculate the total price.

- **Port:** `8082`
- **Depends on:** Product Service (`http://localhost:8081` by default)
- **Storage:** in-memory (`ConcurrentHashMap`)

## Endpoints

| Method | Path      | Description           |
| ------ | --------- | --------------------- |
| POST   | `/orders` | Create an order       |
| GET    | `/orders` | List all orders       |
| GET    | `/health` | Health check          |

### Sample requests

```bash
# Create an order
curl -X POST http://localhost:8082/orders \
     -H "Content-Type: application/json" \
     -d '{"productId":"1","quantity":2}'
# →  HTTP 201
#    {"orderId":"101","productId":"1","productName":"Burger","quantity":2,"totalPrice":20.0}

# List orders
curl http://localhost:8082/orders

# Validation error
curl -X POST http://localhost:8082/orders \
     -H "Content-Type: application/json" \
     -d '{"quantity":0}'
# →  HTTP 400
#    {"timestamp":"...","status":400,
#     "message":"productId: productId must not be null or empty; quantity: quantity must be greater than 0",
#     "path":"/orders"}

# Product not found
curl -X POST http://localhost:8082/orders \
     -H "Content-Type: application/json" \
     -d '{"productId":"999","quantity":1}'
# →  HTTP 404
#    {"timestamp":"...","status":404,"message":"Product not found: 999","path":"/orders"}

# Health check
curl http://localhost:8082/health
# →  {"status":"UP","service":"order-service"}
```

## Project structure

```
src/main/java/com/smartfood/order/
├── OrderServiceApplication.java
├── controller/
│   ├── OrderController.java
│   └── HealthController.java
├── service/OrderService.java
├── client/ProductClient.java
├── repository/OrderRepository.java
├── model/Order.java
├── dto/
│   ├── OrderRequestDto.java
│   ├── OrderResponseDto.java
│   └── ProductDto.java
└── exception/
    ├── ProductNotFoundException.java
    ├── ErrorResponse.java
    └── GlobalExceptionHandler.java
```

## Configuration

`src/main/resources/application.properties`:

```properties
server.port=8082
product.service.url=${PRODUCT_SERVICE_URL:http://localhost:8081}
```

Override the upstream URL with an environment variable:

```bash
PRODUCT_SERVICE_URL=http://my-product-host:8081 mvn spring-boot:run
```

## Run locally

Make sure the **Product Service** is running first on port `8081`, then:

```bash
mvn clean install
mvn spring-boot:run
```

Requires Java 17+ and Maven 3.8+.
