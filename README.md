# # Shop — REST API

A learning project built with Java and Spring Boot to practice backend development and REST API design.

## About the Project

Shop is a backend application for working with products. The project is being developed step by step while learning Java, Spring Boot, and backend development principles.

## Tech Stack

- **Java 21**
- **Spring Boot**
- **Maven**
- **Spring Web**
- **Bean Validation**
- **MySQL** — database configuration

## Features

- REST API endpoints for products
- DTOs for handling incoming requests
- Request data validation
- Centralized exception handling
- Dependency injection using Spring

*The project is under active development, and new features will be added as learning progresses.*

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 21
- Git
- MySQL, if you want to run the application with a local database

### Clone the Repository

```bash
git clone https://github.com/Santa-m1litary/shop.git
cd shop
```

### Configure the Database

The application uses environment variables for database configuration.

Set the required variables in your terminal:

```bash
export DB_URL=jdbc:mysql://localhost:3306/shop
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

Replace `your_password` with your local MySQL password.

Make sure the `shop` database exists before running the application if your current configuration requires it.

**Important:** Never commit real database passwords or other secrets to GitHub.

### Run the Application

On Linux, run:

```bash
./mvnw spring-boot:run
```

The application will normally be available at:

```text
http://localhost:8080
```

## API

The project includes endpoints for working with products.

Example endpoint:

```http
POST /product
```

The request body is expected to contain product data in the format defined by `ProductCreateDto`.

Use the HTTP request files in the project to explore and test the available endpoints.

## Project Structure

```text
shop/
├── src/
│   └── main/
│       ├── java/com/maxim/shop/
│       │   ├── Entity/
│       │   ├── Repository/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── service/
│       │   ├── ApiError.java
│       │   ├── GlobalExceptionHandler.java
│       │   └── ShopApplication.java
│       └── resources/
│           └── application.properties
├── .gitignore
├── pom.xml
└── README.md
```

## Learning Goals

This project is used to practice:

- Java fundamentals and object-oriented programming
- Spring Boot application development
- REST API design
- Dependency injection
- DTOs and request validation
- Exception handling
- Git and GitHub workflows 

## Status

🚧 In development.

## Author

**Santa-m1litary**

GitHub: [@Santa-m1litary](https://github.com/Santa-m1litary)