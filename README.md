# ShopEasy – Full Stack E-Commerce Application

ShopEasy is a full-stack e-commerce web application built with **React.js**, **Spring Boot**, and **MySQL**. Users can browse products, register and log in, manage a shopping cart, place orders, and view their order history.

## Features

- User registration and login
- Browse products and view product information
- Add products to the shopping cart
- Update quantities and remove cart items
- Checkout and place orders
- View order history
- Store users, products, carts, and orders in MySQL
- Update product stock and calculate order totals on the backend

> **Payment note:** The current payment flow is for demonstration purposes. It records the selected payment method; it does not process real payments through a payment gateway.

## Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | React.js, JavaScript, HTML, CSS |
| Backend | Java, Spring Boot, Spring Data JPA |
| Database | MySQL |
| API | REST |
| Build tools | npm, Maven |
| Version control | Git, GitHub |

## Architecture

```text
User
 |
 v
React Frontend
 |
 | REST API requests
 v
Spring Boot Backend
 |
 | Spring Data JPA
 v
MySQL Database
```

## Project Structure

```text
ShopEasy-FullStack/
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── assets/
│   │   ├── components/
│   │   ├── context/
│   │   ├── css/
│   │   ├── data/
│   │   ├── pages/
│   │   └── utils/
│   ├── package.json
│   └── README.md
├── backend/
│   ├── src/main/java/com/shopeasy/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── entity/
│   │   ├── repository/
│   │   └── service/
│   ├── src/main/resources/
│   ├── pom.xml
│   └── README.md
└── README.md
```

## Prerequisites

- Java 25 (or the Java version configured for this project)
- Node.js and npm
- MySQL Server 8
- Git

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/Srikanth2858/ShopEasy-FullStack.git
cd ShopEasy-FullStack
```

### 2. Create the database

Run this in MySQL Workbench or the MySQL command line:

```sql
CREATE DATABASE shopeasy_db;
```

### 3. Configure the backend

Go to `backend/src/main/resources/`.

Copy `application.properties.example` to a new local file named `application.properties`. Update the local file with your own MySQL username and password:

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

**Security:** Do not commit `application.properties` or any file containing database credentials. The actual local configuration is excluded by `.gitignore`.

### 4. Run the backend

Open a terminal:

```bash
cd backend
```

Windows CMD:

```cmd
mvnw.cmd spring-boot:run
```

PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend URL: `http://localhost:8080`

### 5. Run the frontend

Open a second terminal from the project root:

```bash
cd frontend
npm install
npm start
```

The React development server normally runs at `http://localhost:3000`. If a different port is displayed in the terminal, open that URL. Keep both frontend and backend running.

## Main API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register a user |
| POST | `/api/auth/login` | Log in a user |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get a product |
| POST | `/api/products` | Add a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |
| GET | `/api/cart/{userId}` | Get a user's cart |
| POST | `/api/cart/{userId}/add` | Add an item to cart |
| PUT | `/api/cart/{userId}/update/{productId}` | Update cart quantity |
| DELETE | `/api/cart/{userId}/remove/{productId}` | Remove a cart item |
| DELETE | `/api/cart/{userId}/clear` | Clear the cart |
| POST | `/api/orders/{userId}/place` | Place an order |
| GET | `/api/orders/{userId}` | Get a user's orders |

## Screenshots

Create a `docs/screenshots/` folder and add screenshots of your actual application. Then use image links such as:

```markdown
![Home Page](docs/screenshots/home.png)
![Products Page](docs/screenshots/products.png)
![Shopping Cart](docs/screenshots/cart.png)
![Orders Page](docs/screenshots/orders.png)
```

## Future Enhancements

- Integrate a real payment gateway
- Add JWT-based authentication and authorization
- Add an admin dashboard
- Add product reviews and ratings
- Add order cancellation and tracking
- Deploy the frontend and backend

## Learning Outcomes

- Building reusable React components
- Integrating a frontend with REST APIs
- Developing backend services with Spring Boot
- Managing relational data using Spring Data JPA and MySQL
- Implementing cart and order workflows
- Using Git and GitHub for version control

## Author

**Srikanth**  
B.Tech – Computer Science and Engineering

## Repository

[ShopEasy-FullStack on GitHub](https://github.com/Srikanth2858/ShopEasy-FullStack)
