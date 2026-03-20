# Inventory Service

This is a Spring Boot microservice that manages a list of products stored in an in-memory H2 database.

## How to Run

1. Open the project in IntelliJ IDEA
2. Run `InventoryServiceApplication.java`
3. Service starts on port 8080

## API Endpoint

GET http://localhost:8080/api/products

Returns a list of all available products with name and price in USD.

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- H2 In-Memory Database
- Maven
