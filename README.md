# E-Commerce Backend

A production-ready RESTful backend for a full-featured e-commerce platform. Supports end-to-end customer and seller workflows — authentication, product catalog, cart management, and order processing — built on a clean layered architecture.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3 |
| ORM | Spring Data JPA / Hibernate |
| Database | MySQL 8 |
| Validation | Spring Boot Starter Validation |
| API Docs | Springdoc OpenAPI (Swagger UI) |
| Build Tool | Maven |

---

## Architecture

```
src/main/java/com/anik/
├── controller/         # REST layer — request routing and response mapping
│   ├── CartController
│   ├── CustomerController
│   ├── LoginController
│   ├── OrderController
│   ├── ProductController
│   └── SellerController
│
├── service/            # Business logic layer
│   ├── CartService / CartItemService
│   ├── CustomerService
│   ├── LoginLogoutService
│   ├── OrderService
│   ├── ProductService
│   └── SellerService
│
├── repository/         # Data access layer (Spring Data JPA)
│   ├── CartDao / CartItemDao
│   ├── CustomerDao / OrderDao
│   ├── ProductDao / SellerDao
│   ├── AddressDao / SessionDao
│
├── models/             # Entities, DTOs, and Enums
│   ├── Customer / CustomerDTO / CustomerUpdateDTO
│   ├── Seller / SellerDTO
│   ├── Product / ProductDTO / ProductStatus
│   ├── Cart / CartDTO / CartItem
│   ├── Order / OrderDTO / OrderStatusValues
│   ├── Address / CreditCard
│   ├── UserSession / SessionDTO
│   └── CategoryEnum / StateEnum
│
├── exception/          # Centralized error handling
│   ├── GlobalExceptionHandler
│   ├── ErrorDetails
│   └── [domain-specific exceptions]
│
└── ECommerceBackendApplication.java
```

---

## Features

- **Authentication** — Session-based login/logout for customers and sellers
- **Customer Management** — Registration, profile updates, address and credit card management
- **Seller Management** — Seller onboarding, profile management, and product ownership
- **Product Catalog** — CRUD operations with category filtering and status lifecycle
- **Cart** — Add/remove items, quantity adjustments, persistent cart state
- **Orders** — Order placement and enum-driven status transitions
- **Error Handling** — Unified error responses via a global exception handler

---

## ER Diagram

![ER Diagram](https://github.com/user-attachments/assets/54abca5c-13fb-4187-9014-443d50c14dd9)

---

## Getting Started

### Prerequisites

- Java 17+
- MySQL 8+
- Maven 3.6+

### Setup

```bash
# 1. Clone the repository
git clone https://github.com/mukherjeeAnik/E-Commerce-Backend.git
cd E-Commerce-Backend

# 2. Create the database
mysql -u root -p -e "CREATE DATABASE ecommercedb;"

# 3. Configure credentials
# Edit src/main/resources/application.properties
spring.datasource.username=your_username
spring.datasource.password=your_password

# 4. Run
./mvnw spring-boot:run
```

Server starts at `http://localhost:8009`

---

## Configuration

```properties
# Server
server.port=8009

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/ecommercedb
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Swagger
springdoc.swagger-ui.path=/swagger-ui.html

# Misc
spring.mvc.throw-exception-if-no-handler-found=true
spring.web.resources.add-mappings=false
spring.jackson.mapper.ACCEPT_CASE_INSENSITIVE_ENUMS=true
```

> Schema is auto-managed by Hibernate. No manual migrations required for local setup.

---

## API Documentation

Interactive Swagger UI available at:

```
http://localhost:8009/swagger-ui.html
```

---

## License

MIT License. See [LICENSE](LICENSE) for details.
