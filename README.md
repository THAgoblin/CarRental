# Car Rental Management System

A full-stack car rental management application built with Java, Spring Boot, MySQL, and JavaScript.

## About

This project was built to put my Java knowledge into practice and explore how a real-world backend application is designed and developed.

It started as a way to move beyond tutorials and small exercises. Throughout the development process, I worked on designing the backend architecture, building REST APIs, managing database relationships, implementing business logic, and connecting the backend to a frontend.

## Features

- **Vehicle Management:** Create, update, view, and delete cars and motorcycles.
- **Customer Management:** Manage customer information.
- **Rental Management:** Create rentals, track rental periods, and process vehicle returns.
- **Payment Management:** Record payments and manage payment statuses.
- **Image Uploads:** Upload and store vehicle images.
- **Dashboard:** Display rental statistics and revenue.
- **Search and Filtering:** Search vehicles and filter available options.

## Technologies

| Area | Technologies |
|---|---|
| Backend | Java, Spring Boot |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL |
| Frontend | HTML, CSS, JavaScript |
| Build Tool | Maven |
| Libraries | Lombok |
| Development Tools | IntelliJ IDEA, MySQL Workbench, Postman |
| Version Control | Git, GitHub |

## Backend Architecture

The backend follows a layered architecture:

- **Controller:** Handles incoming HTTP requests and returns responses.
- **Service:** Contains business logic and application operations.
- **Repository:** Handles database access through Spring Data JPA.
- **Model:** Represents the application's entities and database structure.
- **DTO:** Defines the data exchanged between the backend and frontend.

Dependency injection is used to connect the different layers.

## Database

MySQL is used to store application data.

The main entities are:

- Vehicle
- Car
- Motorcycle
- Customer
- Rental
- PaymentRecord

The project uses JPA entity relationships and inheritance to represent the application's data model.

A database export containing the schema and sample data is included in:

`database/carrental.sql`

## API Endpoints

| Endpoint | Description |
|---|---|
| `/vehicles` | Vehicle management |
| `/vehicles/cars` | Retrieve cars |
| `/vehicles/motorcycles` | Retrieve motorcycles |
| `/customers` | Customer management |
| `/rentals` | Rental management |
| `/payments` | Payment management |

## Technical Challenges

Some of the main challenges I worked on during development included:

- **Entity Relationships:** Managing relationships between customers, vehicles, rentals, and payments.
- **JPA Inheritance:** Representing cars and motorcycles as specialized vehicle entities.
- **Image Uploads:** Handling multipart requests and storing uploaded images.
- **Business Logic:** Preventing customers with existing rentals from being deleted.
- **Payment Validation:** Preventing duplicate payments and checking payment status before processing vehicle returns.
- **DTOs:** Separating database entities from the data exchanged with the frontend.

## Screenshots

### Dashboard

![Dashboard](screenshots/Dashboard.jpeg)

### Vehicles

![Vehicles](screenshots/Vehicles.jpeg)

### Customers

![Customers](screenshots/Customers.jpeg)

### Rentals

![Rentals](screenshots/Rentals.jpeg)

### Payments

![Payments](screenshots/Payments.jpeg)

## What I Learned

Through this project, I gained practical experience with:

- Building REST APIs using Spring Boot.
- Connecting Java applications to MySQL.
- Working with Spring Data JPA and Hibernate.
- Implementing CRUD operations.
- Understanding dependency injection and layered architecture.
- Working with DTOs and JSON.
- Handling file uploads.
- Implementing business rules and validation.
- Connecting a Java backend to a JavaScript frontend.
- Testing API endpoints using Postman.
- Managing source code with Git and GitHub.

## Future Improvements

Possible improvements and additional features include:

- User authentication and role-based authorization.
- Online payment integration.
- Advanced vehicle filtering.
- Email notifications.
- Cloud-based image storage.
- Unit and integration testing.
- Application deployment.

## Getting Started

### Prerequisites

- Java JDK 26
- MySQL
- IntelliJ IDEA (recommended)
- A web browser

### 1. Clone the repository

```bash
git clone https://github.com/THAgoblin/CarRental.git
```

### 2. Import the database

Import `database/carrental.sql` into MySQL Workbench.

The SQL file contains the database structure and sample data.

### 3. Configure the database

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/carrental
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
```

Set the `DB_PASSWORD` environment variable to your local MySQL password.

### 4. Run the backend

Open the project in IntelliJ IDEA and run:

`CarRentalApplication.java`

The backend starts at:

`http://localhost:8080`

### 5. Open the frontend

Open `frontend/index.html` in your browser.

The frontend communicates with the Spring Boot backend running locally.