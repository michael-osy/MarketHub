# MarketHub

**A Multi-vendor E-Commerce Platform built with Java and Spring Boot.**

MarketHub is a portfolio project focused on building a scalable e-commerce application with a clean backend architecture. It starts as a centralized online shop and is designed to evolve into a multi-vendor marketplace.

> **Project status:** Work in Progress 🚧

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4 | Application framework |
| Spring MVC | Web layer and REST API |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Data access |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Flyway | Database migrations |
| Maven | Build and dependency management |
| JUnit 5 / Mockito | Testing |

Additional technologies planned: Thymeleaf, Bootstrap 5, Docker and OpenAPI.

## Architecture

The application follows a layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

This separation keeps HTTP handling, business logic and data access independent and maintainable.

## Planned Features

### Version 0.1 – Foundation
- [x] Spring Boot project setup
- [x] Maven configuration
- [x] PostgreSQL connection
- [x] Flyway integration
- [ ] Database schema and initial migrations
- [ ] User registration and authentication
- [ ] Role-based authorization
- [ ] Product catalog
- [ ] Product and category management
- [ ] REST API

### Future Development
- Shopping cart and order management
- Simulated payment processing
- Inventory management
- Seller profiles and dashboards
- Multi-vendor marketplace functionality
- Automated tests and Docker support
- API documentation

## User Roles

The planned authorization model includes:

- **BUYER** – Browse products, manage a shopping cart and place orders.
- **SELLER** – Manage products and orders.
- **BUYER + SELLER** – Access both buyer and seller functionality.
- **ADMIN** – Manage users, products, categories and orders.

## Getting Started

### Prerequisites

- JDK 25
- PostgreSQL
- Git

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/michael-osy/MarketHub.git
   cd MarketHub
   ```

2. Create a PostgreSQL database named `markethub` and a database user with appropriate permissions.

3. Configure the following environment variables:

   ```text
   DB_USERNAME=your_database_username
   DB_PASSWORD=your_database_password
   ```

4. Run the application:

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

**Note:** Database migrations and application features are still under development.

## Project Goals

The main goals of this project are to:

- Apply Java and Spring Boot knowledge in a realistic application.
- Build a maintainable backend using layered architecture.
- Implement authentication, authorization and business logic.
- Work with relational databases and transaction management.
- Gain practical experience with testing, documentation and deployment.

---

**MarketHub – Built as a learning project and continuously improved.**
