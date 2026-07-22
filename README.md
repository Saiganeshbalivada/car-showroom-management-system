# Car Showroom Management System

## Overview

Car Showroom Management System is a Spring Boot REST API application developed to manage cars and showrooms efficiently. The application provides CRUD operations, advanced search capabilities, pagination, sorting, validation, exception handling, and Swagger API documentation.

This project is built using Spring Boot, Spring Data JPA, Oracle Database, and Maven.

---

## Features

### Car Management

* Add a new Car
* View all Cars
* Update Car price
* Delete Car
* Assign ShowRoom to Car

### Search Operations

* Find Cars by Brand
* Find Car by Model
* Find Cars by Price
* Find Cars by Brand and Price
* Find Cars Between Price Range
* Find Cars by Brand Starting With
* Find Cars by Brand Containing
* Find Cars by Brand Ending With

### Pagination & Sorting

* Pagination support
* Sort Cars by Price (Ascending)
* Sort Cars by Price (Descending)
* Sort Cars by Brand
* Sort Cars by Brand and Price

### Additional Features

* Bean Validation
* Global Exception Handling
* Swagger/OpenAPI Documentation
* One-to-Many Relationship Mapping
* RESTful APIs
* Oracle Database Integration

---

## Technologies Used

* Java 21
* Spring Boot
* Spring Data JPA
* Oracle Database
* Maven
* Swagger (OpenAPI)
* Lombok
* Git & GitHub

---

## Project Structure

```text
src/main/java/com/nit

├── controller
├── entity
├── exception
├── repository
├── service
└── CarShowroomManagementSystemApplication.java
```

---

## API Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

The project uses:

* `@Tag`
* `@Operation`

for professional API documentation.

---

## Database Configuration

```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1522:orcl
spring.datasource.username=c##sai
spring.datasource.password=*******
spring.jpa.hibernate.ddl-auto=update
```

---

## Sample Endpoints

### Car APIs

```text
GET     /car/all
POST    /car/add
PUT     /car/update/{id}/{price}
DELETE  /car/delete/{id}

GET     /car/byBrand/{brand}
GET     /car/byModel/{model}
GET     /car/byPrice/{price}

GET     /car/byBrandAndPrice
GET     /car/byPriceBetwee

GET     /car/byStarting/{brand}
GET     /car/byContaining/{brand}
GET     /car/byEnding/{brand}

GET     /car/page/{pageNo}

GET     /car/sortbyprice_asc
GET     /car/sortbyprice_desc
GET     /car/sortbybrand
GET     /car/sortbybrandandprice
```

---

## Getting Started

1. Clone the repository.

```bash
git clone https://github.com/Saiganeshbalivada/car-showroom-management-system.git
```

2. Configure Oracle Database.

3. Update `application.properties`.

4. Run the application.

5. Open Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Future Enhancements

* Spring Security
* JWT Authentication
* Role-Based Access Control
* Unit Testing
* Docker Support
* Microservices Architecture

---

## Author

**Sai Ganesh Balivada**

* GitHub: https://github.com/Saiganeshbalivada
* LinkedIn: https://www.linkedin.com/in/sai-ganesh-balivada-7929b328a

---

## License

This project is developed for learning and educational purposes.
