# Product CRUD REST API

This project is a simple RESTful CRUD API built using **Java 25** and **Spring Boot 4**.
It provides APIs to create, read, update, and delete products using a relational database.

---

## Technologies Used

- Java 25
- Spring Boot 4
- Spring Data JPA
- PostgreSQL
- Maven
- Lombok
- Swagger / OpenAPI

---

## Project Features

- Create, Read, Update, Delete (CRUD) operations
- Partial update support
- Centralized exception handling
- Standardized API responses
- Logging using SLF4J
- Swagger API documentation

---

## Product Entity

- id (Long, auto-generated)
- name (String)
- description (String)
- price (BigDecimal)

---

## API Base Path
http://localhost:8081


## API Endpoints

| Method | Endpoint | Description |
|------|--------|-------------|
| GET | /products | Get all products |
| GET | /products/{id} | Get product by ID |
| POST | /products | Create new product |
| PUT | /products/{id} | Update product |
| DELETE | /products/{id} | Delete product |

---

## Maven Commands

mvn clean install

## Run/start
mvn spring-boot:run

## Swagger OpenApi UI url
http://localhost:8081/swagger-ui/index.html
