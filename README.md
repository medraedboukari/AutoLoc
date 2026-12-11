# 🚗 AutoLoc – Multi-Agency Vehicle Rental Management System

<p align="center">
  <strong>A Spring Boot REST API for managing vehicle rentals across multiple agencies.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" alt="Java 17"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.8-6DB33F?logo=springboot" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql" alt="MySQL"/>
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven" alt="Maven"/>
  <img src="https://img.shields.io/badge/Status-In%20Development-yellow" alt="Development"/>
</p>

---

## 📌 Overview

**AutoLoc** is a multi-agency vehicle rental management platform designed to digitize and simplify the operations of a car rental company.

The platform centralizes vehicle fleet management, customer information, reservations, rental contracts, payments, and agency operations through a RESTful backend application.

It provides a structured solution for managing multiple rental agencies operating in different cities, allowing each agency to manage its own fleet, employees, customers, and rental activities.

This project is developed as part of the **Information Systems Architecture (ASI)** module at **ESPRIT – School of Engineering, Tunisia (Academic Year 2026–2027)**.

## 🎯 Project Objectives

The main objectives of AutoLoc are to:

- Centralize vehicle rental operations across multiple agencies.
- Manage vehicle availability and fleet information.
- Simplify the reservation and rental process.
- Automate contract and payment management.
- Organize employees and agency responsibilities.
- Provide reliable data management through a relational database.
- Expose REST APIs for communication with future frontend applications.

## 👥 User Roles

The platform defines four main user roles:

| Role | Responsibilities |
|---|---|
| Customer | Search available vehicles, make or cancel reservations, and consult rental contracts. |
| Agency Agent | Manage vehicles, validate reservations, create contracts, and register payments. |
| Agency Manager | Supervise agency operations, manage employees, and access agency statistics. |
| Administrator | Manage agencies, vehicle categories, global statistics, and platform configuration. |

## ⚙️ Functional Modules

### 1. Agency Management
- Manage multiple rental agencies.
- Organize agencies by location.
- Manage agency employees.

### 2. Vehicle Fleet Management
- Register and update vehicles.
- Manage vehicle categories (City Cars, Sedans, SUVs, Utility Vehicles).
- Track vehicle availability and operational status.
- Manage vehicle maintenance.

### 3. Customer Management
- Create and manage customer profiles.
- Retrieve customer information.
- Associate customers with reservations and rental contracts.

### 4. Reservation Management
- Create vehicle reservations.
- Manage reservation information and status.
- Validate and cancel reservations.
- Track reservation periods.

### 5. Contract Management
- Generate rental contracts from reservations.
- Associate contracts with customers and vehicles.
- Manage rental contract information.

### 6. Payment Management
- Associate payments with rental contracts.
- Register payment information.
- Maintain payment records.

### 7. Maintenance Management
- Record vehicle maintenance operations.
- Track maintenance information.
- Monitor vehicle operational status.

### 8. Reporting and Statistics
- Support agency-level operational reporting.
- Provide a foundation for global business statistics.

## 🏗️ Architecture

AutoLoc follows a layered backend architecture based on Spring Boot.

```text
                  CLIENT APPLICATIONS
                          |
                          v
                  REST API (HTTP)
                          |
                          v
                +-------------------+
                |   Controllers     |
                |   Spring MVC      |
                +-------------------+
                          |
                          v
                +-------------------+
                |     Services      |
                | Business Logic    |
                +-------------------+
                          |
                          v
                +-------------------+
                |   Repositories    |
                |   Spring Data JPA |
                +-------------------+
                          |
                          v
                +-------------------+
                |      MySQL        |
                |    Database       |
                +-------------------+
```

### Architectural Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and REST API responses. |
| Service | Implements application business logic. |
| Repository | Handles database operations through Spring Data JPA. |
| Entity | Represents the relational database model. |
| DTO / Mapper | Supports data transfer and object mapping where implemented. |

## 🛠️ Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java 17 |
| Backend Framework | Spring Boot 4 |
| Web Development | Spring MVC |
| ORM | Hibernate / JPA |
| Database | MySQL |
| Data Access | Spring Data JPA |
| Object Mapping | MapStruct |
| Boilerplate Reduction | Lombok |
| Validation | Jakarta Bean Validation |
| API Documentation | Springdoc OpenAPI / Swagger UI |
| Build Automation | Apache Maven |
| API Testing | Postman |
| Version Control | Git & GitHub |
| Development Environment | IntelliJ IDEA |

## 📂 Project Structure

```text
AutoLoc/
│
├── .mvn/
│   └── wrapper/
│
├── .postman/
│
├── docs/
│
├── postman/
│   └── globals/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── tn/esprit/
│   │   │       └── ...
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## 🚀 Getting Started

Follow these instructions to run AutoLoc locally.

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 17 or later.
- MySQL Server.
- Apache Maven (optional, since Maven Wrapper is included).
- IntelliJ IDEA or another Java IDE.
- Postman (for API testing).

### 1. Clone the Repository

```bash
git clone https://github.com/medraedboukari/AutoLoc.git
```

Navigate to the project directory:

```bash
cd AutoLoc
```

### 2. Configure the Database

Start your MySQL server and create the database:

```sql
CREATE DATABASE autoloc_db;
```

Configure your database connection in:

`src/main/resources/application.properties`

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/autoloc_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

server.port=8089
```

**Note:** Adapt the database credentials and configuration to your local environment. Use environment variables or external configuration for production credentials.

### 3. Build the Project

On Linux / macOS:

```bash
./mvnw clean install
```

On Windows:

```bash
mvnw.cmd clean install
```

Alternatively:

```bash
mvn clean install
```

### 4. Run the Application

On Linux / macOS:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Or run the main Spring Boot application class directly from IntelliJ IDEA.

The application is configured to run on:

```text
http://localhost:8089
```

## 📖 API Documentation

AutoLoc uses Springdoc OpenAPI to document its REST API.

Once the application is running, access the Swagger UI at:

```text
http://localhost:8089/swagger-ui/index.html
```

The API documentation provides an interface for exploring and testing the available endpoints.

## 🧪 API Testing

Postman is used to test and validate the REST API endpoints.

The repository includes Postman-related resources:

- `.postman/`
- `postman/globals/`

Import the available collection and environment files into Postman when applicable.

## 🔄 Development Workflow

The project follows an iterative development process:

1. Project initialization and environment configuration.
2. Database entity modeling.
3. Entity relationships and JPA mapping.
4. Repository implementation.
5. Service layer and dependency injection.
6. REST controller development.
7. API validation and testing.
8. Documentation and continuous improvement.

## 🔮 Future Improvements

Potential improvements include:

- Authentication and authorization using Spring Security and JWT.
- Role-based access control.
- Advanced vehicle availability and reservation management.
- Automated rental pricing calculations.
- Scheduled tasks for reservation expiration and payment reminders.
- Advanced reporting and analytics.
- Frontend integration.
- Docker-based deployment.
- CI/CD automation with Jenkins.
- Automated unit and integration testing.

## 👨‍💻 Author

**Mohamed Raed Boukari**

Computer Science Engineering Student – ESPRIT, Tunisia.

- GitHub: [@medraedboukari](https://github.com/medraedboukari)
- Project: [AutoLoc](https://github.com/medraedboukari/AutoLoc)

## 📄 License

This project is developed for academic and educational purposes.

---

<p align="center">
  <strong>AutoLoc – Simplifying Vehicle Rental Management.</strong>
</p>
