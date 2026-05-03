# Employee Management System

A Spring Boot application for managing employees and departments.

---

# Technologies Used

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Security
* JWT Authentication
* PostgreSQL
* Swagger / OpenAPI

---

# How to Run the Application

## 1. Create PostgreSQL Database

```sql
CREATE DATABASE employee_management_system;
```

---

## 2. Configure Database

Update `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:1234/employee_management_system
    username: postgres
    password: root

jwt:
  secret: amr-fawzi-30-5-2000-super-secret-key-rawafed-tech-assignment-task
  expiration: 86400000
```


## 4. Run Application

```bash
mvn spring-boot:run
```

---

# Swagger URL

```text
http://localhost:8080/swagger-ui.html
```

---

# Main Features

* Employee CRUD APIs
* Department CRUD APIs
* JWT Authentication
* Role-Based Authorization
* Pagination & Sorting
* Global Exception Handling
* Validation
* Logging

---

# Roles

| Role     | Permissions         |
| -------- | ------------------- |
| ADMIN    | Full access         |
| HR       | Manage employees    |
| EMPLOYEE | Read employees only |

---

# Important Design Decisions

## DTO Usage

Used DTOs instead of returning entities directly to keep APIs clean and secure.

---

## JWT Authentication

Used JWT for stateless authentication instead of sessions.

---

## Global Exception Handling

Added centralized exception handling for consistent API responses.

---

## Pagination

Implemented pagination to avoid returning huge datasets.

---

## Fetch Optimization

Used fetch joins/entity graphs to avoid N+1 query problems.

---

# Future Improvements

* Refresh tokens
* Docker support
* Unit & integration testing
* Flyway database migrations
* Redis caching
* Rate limiting
* CI/CD pipeline
