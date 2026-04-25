# Product Service

Spring Boot microservice that exposes the product catalog for the Smart Food Ordering System.

- **Port:** `8081`
- **Storage:** in-memory (`ConcurrentHashMap`)

## Endpoints

| Method | Path             | Description           |
| ------ | ---------------- | --------------------- |
| GET    | `/products`      | List all products     |
| GET    | `/products/{id}` | Get one product by id |
| GET    | `/health`        | Health check          |

### Sample responses

```bash
$ curl http://localhost:8081/products
[
  {"id":"1","name":"Burger","price":10.0},
  {"id":"2","name":"Pizza","price":25.0},
  {"id":"3","name":"Pasta","price":15.0},
  {"id":"4","name":"Salad","price":8.0},
  {"id":"5","name":"Soda","price":3.0}
]

$ curl http://localhost:8081/products/1
{"id":"1","name":"Burger","price":10.0}

$ curl http://localhost:8081/products/999
{
  "timestamp":"...",
  "status":404,
  "message":"Product not found: 999",
  "path":"/products/999"
}

$ curl http://localhost:8081/health
{"status":"UP","service":"product-service"}
```

## Project structure

```
src/main/java/com/smartfood/product/
├── ProductServiceApplication.java
├── controller/
│   ├── ProductController.java
│   └── HealthController.java
├── service/ProductService.java
├── repository/ProductRepository.java
├── model/Product.java
├── dto/ProductDto.java
└── exception/
    ├── ProductNotFoundException.java
    ├── ErrorResponse.java
    └── GlobalExceptionHandler.java
```

## Run locally

```bash
mvn clean install
mvn spring-boot:run
```

Requires Java 17+ and Maven 3.8+.
