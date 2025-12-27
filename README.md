# SneakerShop – Online Sneaker Ordering System 

**SneakerShop** is the backend part of an online sneaker ordering system.  
The project is built with **Spring Boot** and works via **REST API**.

---

## ✅ Functional (What the system can do)

- **Authentication**
  - Register
  - Login
- **User management**
  - View / update my profile
  - Admin can change user **role** and **status**
- **Sneakers**
  - Create / update / delete sneakers (with **Brand**)
  - Get sneakers
- **Brands**
  - Create / delete brands
  - Get brands
- **Orders**
  - Create order (with items)
  - Get orders
  - Update order status

**Roles & Permissions**
- `USER` (default after registration)
- `MANAGER`
- `ADMIN`

---

## 🔐 Security

- **Spring Security**
- **HTTP Basic Auth**
- Method-level access control using `@PreAuthorize` (for `ADMIN` / `MANAGER`)

> Public endpoints: `/api/auth/register`, `/api/auth/login`  
> All other endpoints require authentication.

---

## 🛠️ Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Liquibase (Database Migration, YAML changelogs)
- MapStruct (DTO ↔ Entity mapping)
- Lombok
- JUnit 5 + Mockito (Unit Tests)
- Gradle
- Docker Compose (PostgreSQL)

---

## 📂 Project Architecture

**controller → service → repository → database**

### Packages (Structure)

- `config`
  - `SecurityConfig` – Spring Security configuration
- `controller`
  - REST endpoints:
    - `AuthController`
    - `UserController`
    - `SneakerController`
    - `BrandController`
    - `OrderController`
- `dto`
  - Request/Response DTO models used by the API (`dto/request`, `dto/response`)
- `entity`
  - Database entity classes:
    - `User`, `Sneaker`, `Brand`, `Order`, `OrderItem`
    - Enums: `Role`, `UserStatus`, `OrderStatus`
- `mapper`
  - MapStruct mappers for DTO ↔ Entity conversion
- `repository`
  - Spring Data JPA repositories (database access layer)
- `service`
  - Business logic layer (`service` + `service/impl`)
- `resources`
  - `application.properties`
  - Liquibase changelogs
- `test`
  - Service layer unit tests (JUnit 5 + Mockito)
