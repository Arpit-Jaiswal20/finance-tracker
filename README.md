# Finance Data Processing and Access Control Backend

## Overview

This project is a backend system for a finance dashboard that manages users, financial records, and provides summary analytics. It implements role-based access control using JWT authentication and follows a clean layered architecture.

---

## Tech Stack

* Java
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA (Hibernate)
* MySQL
* Maven

---

## Architecture

The project follows a layered architecture:

Controller → Service → Repository → Database

* Controller: Handles API requests
* Service: Contains business logic
* Repository: Handles database interaction

---

## User and Role Management

The system supports role-based access:

| Role    | Permissions                                      |
| ------- | ------------------------------------------------ |
| ADMIN   | Full access including user and record management |
| ANALYST | Manage and view financial records                |
| VIEWER  | View dashboard data only                         |

### Features

* Create and manage users
* Assign roles to users
* Activate or deactivate users
* Restrict access based on roles

---

## Authentication

* JWT-based authentication is implemented
* Users log in using email and password
* A token is generated and required for accessing secured APIs

### Login API

POST /users/login

### Response

```json id="qzq3l6"
{
  "token": "JWT_TOKEN"
}
```

### Usage

Include the token in request headers:

```id="yqpg64"
Authorization: Bearer <token>
```

---

## Financial Records

Each financial record includes:

* Amount
* Type (INCOME or EXPENSE)
* Category
* Date
* Notes or description

### Supported Operations

* Create records
* View records
* Update records
* Delete records
* Filter records by type and category

---

## Dashboard APIs

The system provides aggregated data for dashboard usage:

* Total income
* Total expenses
* Net balance
* Category-wise totals
* Recent activity
* Monthly trends

---

## Access Control

Role-based access control is implemented using Spring Security:

* /users/** → ADMIN only
* /records/** → ADMIN and ANALYST
* /dashboard/** → ADMIN, ANALYST, and VIEWER

---

## Validation and Error Handling

* Input validation using Jakarta Validation annotations
* Global exception handling using @RestControllerAdvice
* Meaningful error responses
* Proper HTTP status codes

---

## Data Persistence

* MySQL database is used
* ORM is handled using Spring Data JPA and Hibernate
* Entities are mapped to relational tables

---

## API Testing

APIs can be tested using Postman.

### Basic Flow

1. Create a user with ADMIN role
2. Log in to receive JWT token
3. Use the token to access secured endpoints

---

## Setup Instructions

1. Clone the repository
2. Configure MySQL in application.properties

```id="sd64l2"
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=your_password
```

3. Build and run the project

```id="nq3xj3"
mvn clean install
mvn spring-boot:run
```

---

## Features Implemented

* JWT authentication
* Role-based access control
* CRUD operations for financial records
* Filtering and data processing
* Dashboard analytics
* Validation and error handling

---

## Assumptions

* Only ADMIN users can create new users
* Users must be active to log in
* Role-based permissions control API access

---

## Future Improvements

* Pagination for large datasets
* API documentation integration
* Unit and integration testing
* Soft delete functionality

---

## Conclusion

This project demonstrates backend development concepts including API design, authentication, authorization, data processing, and structured architecture. It focuses on clarity, maintainability, and real-world backend practices.
