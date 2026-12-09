# ShopEasy Backend

This folder contains the Spring Boot REST API for the ShopEasy e-commerce application. It handles user operations, products, cart operations, and order processing.

## Features

- User registration and login endpoints
- Product retrieval and management
- Add, update, remove, and clear cart items
- Place orders and retrieve order history
- MySQL persistence using Spring Data JPA
- Backend-side order total calculation and stock update during order placement

## Technologies

- Java
- Spring Boot
- Spring Data JPA and Hibernate
- MySQL
- Maven

## Prerequisites

- Java 25 (or the Java version configured for this project)
- MySQL Server 8

## Database Setup

Create the database:

```sql
CREATE DATABASE shopeasy_db;
```

## Configure the Application

In `src/main/resources/`, copy `application.properties.example` to a local file named `application.properties`.

Set your own database credentials in that local file:

```properties
spring.application.name=shopeasy-backend
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/shopeasy_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Do not commit the local `application.properties` file or database credentials.

## Run the Backend

Run from this `backend` directory.

Windows CMD:

```cmd
mvnw.cmd spring-boot:run
```

PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The API server starts at `http://localhost:8080`.

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Log in a user |

### Products

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product details |
| POST | `/api/products` | Add a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

### Cart

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/cart/{userId}` | Get cart items |
| POST | `/api/cart/{userId}/add` | Add an item |
| PUT | `/api/cart/{userId}/update/{productId}` | Update quantity |
| DELETE | `/api/cart/{userId}/remove/{productId}` | Remove an item |
| DELETE | `/api/cart/{userId}/clear` | Clear the cart |

### Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders/{userId}/place` | Place an order |
| GET | `/api/orders/{userId}` | Get order history |

## Package Structure

```text
com.shopeasy/
├── config/       # Application and security configuration
├── controller/   # REST API controllers
├── entity/       # JPA entities
├── repository/   # Database repositories
└── service/      # Business logic
```

## Notes

The current checkout/payment flow is a demonstration. The selected payment method is recorded, but no real payment provider is integrated. Authentication should be strengthened before production deployment.

For complete project instructions, see the main README in the repository root.
