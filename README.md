# 🚗 Car Showroom Management System

A comprehensive Spring Boot REST API application designed to manage Cars and ShowRooms efficiently. The application provides complete CRUD operations, advanced search functionalities, entity relationships, validation, exception handling, pagination, sorting, and API documentation using Swagger.

---

## 📌 Project Overview

The **Car Showroom Management System** is built using Spring Boot and Oracle Database to simulate a real-world showroom management application.

The project allows users to:

* Manage Cars and ShowRooms.
* Assign Cars to ShowRooms.
* Perform advanced search operations.
* Handle exceptions globally.
* Validate incoming requests.
* Access APIs through Swagger UI.
* Perform pagination and sorting operations.

---

## ✨ Features

### 🚘 Car Management

* Add a New Car
* View All Cars
* Update Car Price
* Delete a Car
* Assign ShowRoom to a Car

### 🏢 ShowRoom Management

* Add a New ShowRoom
* View All ShowRooms
* Update ShowRoom Details
* Delete a ShowRoom

### 🔍 Search Operations

* Find Cars by Brand
* Find Car by Model
* Find Cars by Price
* Find Cars by Brand and Price
* Find Cars Between Price Range
* Find Cars by Brand Starting With
* Find Cars by Brand Containing
* Find Cars by Brand Ending With

### 📄 Pagination & Sorting

* Pagination Support
* Sort by Price (Ascending)
* Sort by Price (Descending)
* Sort by Brand
* Sort by Brand and Price

### 🛡️ Additional Features

* Bean Validation
* Global Exception Handling
* One-to-Many Relationship Mapping
* RESTful APIs
* Swagger Documentation
* Oracle Database Integration

---

## 🛠️ Technologies Used

| Technology          | Description                |
| ------------------- | -------------------------- |
| ☕ Java 21           | Programming Language       |
| 🌱 Spring Boot      | Backend Framework          |
| 🗃️ Spring Data JPA | Persistence Layer          |
| 🛢️ Oracle Database | Database                   |
| 📚 Swagger/OpenAPI  | API Documentation          |
| 🔧 Maven            | Build Tool                 |
| 📦 Lombok           | Boilerplate Code Reduction |
| 🐙 Git              | Version Control            |
| 🌐 GitHub           | Source Code Hosting        |

---

## 🏗️ Project Architecture

```text
CarShowroomManagementSystem
│
├── controller
│     ├── CarController
│     └── ShowRoomController
│
├── service
│     ├── CarService
│     └── ShowRoomService
│
├── repository
│     ├── CarRepository
│     └── ShowRoomRepository
│
├── entity
│     ├── CarShowRoom
│     └── ShowRoom
│
├── exception
│     ├── GlobalExceptionHandler
│     └── ResourceNotFoundException
│
└── application.properties
```

---

## 🔗 Entity Relationship

```text
ShowRoom (1)
     |
     |-----> (Many)
               Car
```

* One ShowRoom can have multiple Cars.
* Each Car belongs to one ShowRoom.

---

## 📚 Swagger Documentation

Swagger UI is integrated for testing and documenting APIs.

```text
http://localhost:8080/swagger-ui/index.html
```

The project uses:

* `@Tag`
* `@Operation`

for professional API documentation.

---

## 🚀 Major APIs

### 🚗 Car APIs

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

### 🏢 ShowRoom APIs

```text
POST    /showroom/add
GET     /showroom/all
PUT     /showroom/update
DELETE  /showroom/delete/{id}
```

---

## 🛡️ Validation & Exception Handling

Implemented:

* `@Valid`
* `@NotNull`
* `@NotBlank`
* `@Min`
* `@Max`
* `@Size`

Global exception handling is implemented using:

```java
@RestControllerAdvice
```

Custom Exceptions:

```text
ResourceNotFoundException
```

---

## ⚙️ Database Configuration

```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1522:orcl
spring.datasource.username=c##sai
spring.datasource.password=*******
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Running the Application

1. Clone the repository:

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

## 🎯 Future Enhancements

* Spring Security
* JWT Authentication
* Role-Based Authorization
* Unit Testing
* Docker Integration
* Microservices Architecture

---

## 👨‍💻 Author

### Sai Ganesh Balivada

* GitHub: https://github.com/Saiganeshbalivada
* LinkedIn: https://www.linkedin.com/in/sai-ganesh-balivada-7929b328a

---

## ⭐ Project Highlights

* Built using Spring Boot 4
* Integrated Oracle Database
* Implemented JPA Relationships
* Added Validation & Exception Handling
* Added Pagination & Sorting
* Integrated Swagger Documentation
* Managed using Git & GitHub

---

> "Learning by building real-world projects is the best way to master software development."
