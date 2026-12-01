# Car Rental Management System

## About the Project

I started this project because I wanted to challenge myself and take what I had learned in Java beyond tutorials and small exercises.

I wanted to build something real, make my own decisions, solve problems, and understand how everything fits together behind the scenes.

What started as a vehicle rental system became an opportunity to explore backend development, from building REST APIs and working with databases to handling business logic and connecting everything to a frontend.

## Features

- **Vehicle Management:** Add, update, view, and delete cars and motorcycles.
- **Customer Management:** Manage customer information.
- **Rental Management:** Create rentals, track rental periods, and process vehicle returns.
- **Payment Management:** Record payments and track payment statuses.
- **Image Uploads:** Upload and store vehicle images.
- **Dashboard:** View rental statistics and revenue.
- **Search and Filtering:** Find vehicles and filter available options.

## Technologies Used

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST API
- Maven
- Lombok

**Database**
- MySQL

**Frontend**
- HTML
- CSS
- JavaScript

**Tools**
- IntelliJ IDEA
- Git & GitHub
- Postman

## Backend Architecture

The backend follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains the application's business logic.
- **Repository:** Handles database operations using Spring Data JPA.
- **Model:** Represents the application's entities and database structure.
- **DTO:** Controls the data received from and sent to the frontend.

The application uses dependency injection to connect these layers.

## Database

The project uses MySQL to store application data.

The main entities include:

- Vehicle
- Car
- Motorcycle
- Customer
- Rental
- PaymentRecord

I also worked with entity relationships, inheritance, and Hibernate to manage how the application interacts with the database.

## API Endpoints

| Endpoint                | Description          |
|-------------------------|----------------------|
| `/vehicles`             | Manage vehicles      |
| `/vehicles/cars`        | Retrieve cars        |
| `/vehicles/motorcycles` | Retrieve motorcycles |
| `/customers`            | Manage customers     |
| `/rentals`              | Manage rentals       |
| `/payments`             | Manage payments      |

## Technical Challenges & Solutions

While building this project, I encountered several challenges that helped me understand backend development better.

- **Entity Relationships:** Working with relationships between customers, vehicles, rentals, and payments.
- **Inheritance:** Using JPA inheritance to represent cars and motorcycles as different types of vehicles.
- **Image Uploads:** Handling multipart requests and storing uploaded images.
- **Business Logic:** Preventing customers with existing rentals from being deleted.
- **Payment Validation:** Preventing duplicate payments and checking payment status before allowing vehicle returns.
- **DTOs:** Separating database entities from the data exchanged with the frontend.

## What I Learned

This project helped me move from understanding individual Java concepts to using them together in a complete application.

I gained practical experience with:

- Building REST APIs with Spring Boot.
- Connecting Java applications to MySQL.
- Using Spring Data JPA and Hibernate.
- Implementing CRUD operations.
- Understanding dependency injection and layered architecture.
- Working with DTOs and JSON.
- Handling file uploads.
- Implementing business rules and validation.
- Connecting a Java backend to a JavaScript frontend.
- Testing API endpoints using Postman.

## Screenshots
  
![Dashboard](screenshots/Dashboard.jpeg)
 
![Vehicles](screenshots/Vehicles.jpeg)
 
![Customers](screenshots/Customers.jpeg)
 
![Rentals](screenshots/Rentals.jpeg)
 
![Payments](screenshots/Payments.jpeg)
 
## What's Next?

There are still things I'd like to improve and add as I continue learning:

- **User Authentication:** Registration, login, and role-based access.
- **Online Payments:** Integrating a payment provider.
- **Advanced Search:** More flexible vehicle filtering.
- **Email Notifications:** Sending rental confirmations and reminders.
- **Cloud Storage:** Moving uploaded images to cloud storage.
- **Testing:** Adding unit and integration tests.
- **Deployment:** Making the application accessible online.

## Running the Project

### Prerequisites

- Java JDK 26
- MySQL
- IntelliJ IDEA (recommended)
- A web browser

### 1. Clone the repository

```bash
git clone https://github.com/THAgoblin/CarRental.git
```

### 2. Create the database

Open MySQL and execute:

```sql
CREATE DATABASE carrental;
```

### 3. Configure the database

In `src/main/resources/application.properties`, configure:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/carrental
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
```

Set the `DB_PASSWORD` environment variable to your MySQL password in your IntelliJ Run Configuration.

### 4. Start the backend

Open the project in IntelliJ IDEA and run:

```text
CarRentalApplication.java
```

The Spring Boot application will start on:

```text
http://localhost:8080
```

### 5. Open the frontend

Open `frontend/index.html` in your browser.

The frontend will communicate with the backend running on localhost.