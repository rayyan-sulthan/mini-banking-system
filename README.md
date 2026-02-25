# Mini Banking System API

A RESTful backend API for managing bank accounts and transactions, built with **Java**, **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **Oracle SQL**.

---

## Table of Contents

* [Overview](#overview)
* [Features](#features)
* [Tech Stack](#tech-stack)
* [API Endpoints](#api-endpoints)
* [Setup & Run](#setup--run)
* [Testing](#testing)
* [Swagger Documentation](#swagger-documentation)
* [License](#license)
* [Author](#author)

---

## Overview

The Mini Banking System API allows clients to manage bank accounts and perform financial transactions securely. It ensures **transactional integrity**, **ACID compliance**, and **balance validation** for all operations.

---

## Features

* Create bank accounts with unique account numbers
* Deposit and withdraw funds
* Transfer funds between accounts
* Retrieve transaction history for accounts
* Global exception handling for business rules and validation
* OpenAPI/Swagger documentation for all endpoints

---

## Tech Stack

* **Backend:** Java 21, Spring Boot
* **Persistence:** Spring Data JPA, Hibernate
* **Database:** Oracle SQL
* **Validation:** Jakarta Bean Validation
* **Documentation:** OpenAPI / Swagger UI
* **Build Tool:** Maven

---

## API Endpoints

| Endpoint                                     | Method | Description                     |
| -------------------------------------------- | ------ | ------------------------------- |
| `/api/accounts`                              | POST   | Create a new account            |
| `/api/accounts/{accountNumber}/deposit`      | POST   | Deposit funds into an account   |
| `/api/accounts/{accountNumber}/withdraw`     | POST   | Withdraw funds from an account  |
| `/api/accounts/transfer`                     | POST   | Transfer funds between accounts |
| `/api/accounts/{accountNumber}/transactions` | GET    | Retrieve transaction history    |

---

## Setup & Run

1. **Clone the repository**

```bash
git clone https://github.com/rayyan-sulthan/mini-banking-system.git
cd mini-banking-system
```

2. **Configure Oracle database**

```bash
# Update src/main/resources/application.properties with your DB credentials and connection details
```

3. **Build and run the project**

```bash
mvn clean install
mvn spring-boot:run
```

4. **Access the API**

```bash
# Open in your browser: http://localhost:8080/
```

---

## Testing

* **Postman:** Import endpoints to test CRUD operations
* **Swagger UI:** Access interactive API documentation

---

## Swagger Documentation

Open Swagger UI after running the application:
`http://localhost:8080/swagger-ui/index.html`
Here you can view all endpoints, input parameters, and test API calls interactively.

---

## License

This project is for educational and portfolio purposes. Feel free to use it as a reference for learning or demonstration.

---

## Author

Rayyan Sulthan
GitHub: [https://github.com/rayyan-sulthan](https://github.com/rayyan-sulthan)
