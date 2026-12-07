# E-commerce Backend (Spring Boot)

REST API for a small e-commerce store: products, orders and payments, secured with Spring Security. It is the backend for the Angular app in [ecommerce-frontend](https://github.com/sammoww/ecommerce-frontend).

## Features

- **Products:** list and create products.
- **Orders:** place an order and list orders (returned as DTOs, not raw entities).
- **Payments:** pay for an order and view its payment history, with a `PENDING` / `SUCCESS` status.
- **Security:** every `/API/V1/**` endpoint requires authentication (HTTP Basic). Users are loaded from the database and passwords are hashed with BCrypt.
- **CORS:** configured for the Angular frontend on `localhost:4200`.

## Tech stack

Java 21 · Spring Boot 3.4 · Spring Web · Spring Data JPA (Hibernate) · Spring Security · MySQL · Lombok · Maven

## Project structure

Code is organised by feature, and each feature has its own controller, service, repository and entity:

```
src/main/java/com/example/ecommerce_system/
├── config/     # SecurityConfig, WebConfig (CORS)
├── product/    # Product entity, DTO, repo, service, controller
├── order/      # Order entity, DTO, repo, service, controller
├── payment/    # Payment entity, status enum, repo, service, controller
├── user/       # User entity and repo
└── service/    # UserDetailsService for Spring Security
```

## API

All endpoints are under `/API/V1` and need authentication.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/Products` | List all products |
| POST | `/Products` | Create a product |
| POST | `/saveOrder` | Place an order |
| GET | `/orders` | List orders |
| POST | `/payment/{orderId}` | Pay for an order |
| GET | `/payments/{orderId}` | Payment history for an order |

## Running locally

Requirements: Java 21+, MySQL 8, with a database called `ecommerce`.

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```

The API starts on `http://localhost:9091`. Tables are created automatically by Hibernate (`ddl-auto=update`).
