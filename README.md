# SmartCart Backend

SmartCart Backend is built using Spring Boot and PostgreSQL.

## Features

* REST APIs
* User Authentication
* Product Management
* Cart Management
* Order Management
* PostgreSQL Database Integration

## Technologies Used

* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven
* Java

## Project Structure

```bash
src/main/java
 ├-- controller
 ├-- service
 ├-- repository
 |-- model
```

## Installation

Clone repository:

```bash
git clone https://github.com/Khandith04/smartcart-backend.git
```

Move into backend folder:

```bash
cd smartcart-backend
```

## Database Configuration

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/smartcart
spring.datasource.username=postgres
spring.datasource.password=1234
```

## Run Backend

Using Maven:

```bash
mvn spring-boot:run
```

Or run:

```bash
BackendApplication.java
```

Backend runs on:

```bash
http://localhost:8081
```

## API Endpoints

### Authentication

* POST `/auth/register`
* POST `/auth/login`

### Products

* GET `/products`
* POST `/products`

### Cart

* GET `/cart`
* POST `/cart`
* DELETE `/cart/{id}`

### Orders

* GET `/orders`
* POST `/orders`

## Author

Khandith
