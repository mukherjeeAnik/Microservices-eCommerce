# 🛒 E-Commerce Backend

A production-ready RESTful backend for a full-featured e-commerce platform. Supports end-to-end customer and seller workflows — authentication, product catalog, cart management, and order processing — built on a clean layered architecture.

---

## 🚀 Tech Stack

| Layer      | Technology                     |
| ---------- | ------------------------------ |
| Language   | Java 17                        |
| Framework  | Spring Boot 3                  |
| ORM        | Spring Data JPA / Hibernate    |
| Database   | MySQL 8                        |
| Validation | Spring Boot Starter Validation |
| API Docs   | Springdoc OpenAPI (Swagger UI) |
| Build Tool | Maven                          |

---

## 🏗️ Architecture Overview

> Clean layered architecture following **Controller → Service → Repository** pattern for separation of concerns and scalability.

<p align="center">
  <a href="https://github.com/user-attachments/assets/ba104134-16f4-45a7-b8b0-e13a00dedb3a">
    <img src="https://github.com/user-attachments/assets/ba104134-16f4-45a7-b8b0-e13a00dedb3a" alt="Architecture Diagram" width="900"/>
  </a>
</p>

### Flow Explanation

* **Controller Layer** — Handles HTTP requests, validation, and DTO mapping
* **Service Layer** — Contains core business logic and orchestration
* **Repository Layer** — Interacts with database using Spring Data JPA
* **Database Layer** — MySQL with Hibernate ORM

---

## 📁 Project Structure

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

## 🧠 System Design — Data Model (ER Diagram)

> Designed for real-world scalability — supports multi-seller architecture, order snapshotting, and reusable address modeling.

<p align="center">
  <a href="https://github.com/user-attachments/assets/54abca5c-13fb-4187-9014-443d50c14dd9">
    <img src="https://github.com/user-attachments/assets/54abca5c-13fb-4187-9014-443d50c14dd9" alt="ER Diagram" width="900"/>
  </a>
</p>

### Key Design Decisions

* **Customer → Cart → CartItem** models real-time shopping state
* **Order → OrderItem** stores product snapshot (price consistency)
* **Seller → Product (1:N)** enables multi-vendor system
* **Address reused** for shipping & billing
* **UserSession** enables session-based authentication
* **Enums** enforce strict lifecycle states

---

## ⚙️ Configuration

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

## 🛠️ Getting Started

### Prerequisites

* Java 17+
* MySQL 8+
* Maven 3.6+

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

# 4. Run the application
./mvnw spring-boot:run
```

Server starts at:
👉 http://localhost:8009

---

## 📖 API Documentation

Swagger UI available at:

```
http://localhost:8009/swagger-ui.html
```

---

## 🔑 Features

* **Authentication** — Session-based login/logout for customers and sellers
* **Customer Management** — Profile, addresses, credit cards
* **Seller Management** — Product ownership and lifecycle
* **Product Catalog** — CRUD with category & status control
* **Cart System** — Persistent cart with quantity management
* **Order Processing** — Lifecycle-managed order system
* **Global Exception Handling** — Clean, consistent API errors

---

## 📄 License

MIT License. See [LICENSE](LICENSE) for details.
