

# BusGo - Bus Travel Booking Management System

A web-based Bus Travel Booking Management System developed using
Spring Boot and MySQL to manage bus ticket reservations efficiently.

The application allows passengers to search for available buses,
select seats, book tickets, update reservations, cancel bookings
and generate booking reports through a user-friendly interface.

## Features

- Search available buses by source and destination
- Book new bus tickets
- View all booking records
- Search booking details by ID
- Update existing bookings
- Cancel bus bookings
- Interactive seat selection
- Display available and booked seats
- Prevent duplicate seat bookings
- Automatic ticket fare calculation based on the selected bus
- Filter bookings by source and destination
- Filter bookings by travel date
- Filter bookings by passenger name
- Validate passenger and booking details
- Responsive and user-friendly interface
- REST API integration with the frontend
- Persistent data storage using MySQL

## Technologies Used

### Frontend

- HTML5
- CSS3
- JavaScript
- Fetch API

### Backend

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- REST API
- Jakarta Bean Validation

### Database

- MySQL

### Development Tools

- Eclipse IDE
- Maven
- Postman
- Git
- GitHub
- Railway

## Booking Details

The system manages the following booking information:

- Booking ID
- Passenger Name
- Bus Number
- Source
- Destination
- Travel Date
- Seat Number
- Ticket Fare

## Bus Details

The system maintains the following bus information:

- Bus ID
- Bus Number
- Bus Name
- Bus Type
- Source
- Destination
- Departure Time
- Arrival Time
- Ticket Fare
- Total Seats
- Active Status

## Validation Rules

- Passenger name must not be empty.
- Bus number is required.
- Source and destination must not be empty.
- Source and destination must not be the same.
- Travel date must be the current date or a future date.
- Seat number must be between 1 and 50.
- Seat number must not exceed the total capacity of the bus.
- The selected bus must be available and active.
- The selected route must match the bus route.
- Ticket fare is determined by the selected bus.
- The same seat cannot be booked for the same bus on the same date.
- Booking details must be valid before submission.

## Project Architecture

The application follows a layered architecture:

- Controller Layer: Handles HTTP requests and responses.
- Service Layer: Implements business logic and validation.
- Repository Layer: Performs database operations using Spring Data JPA.
- Entity Layer: Represents database tables.
- DTO Layer: Transfers and validates data between application layers.

### Application Flow

Frontend (HTML, CSS, JavaScript)
        |
        v
REST API / Controller
        |
        v
Service Layer
        |
        v
Repository Layer
        |
        v
MySQL Database

## Database Setup

1. Install MySQL Server.

2. Open the MySQL command line.

   ```bash
   mysql -u root -p
   ```

3. Create the database.

   ```sql
   CREATE DATABASE IF NOT EXISTS busticketdb;
   ```

4. Select the database.

   ```sql
   USE busticketdb;
   ```

5. Configure the database connection in:

   `src/main/resources/application.properties`

   ```properties
   spring.application.name=BusTravelBooking

   spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/busticketdb}
   spring.datasource.username=${DB_USERNAME:root}
   spring.datasource.password=${DB_PASSWORD}

   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true

   server.port=${PORT:8080}
   ```

6. Set the database password using the `DB_PASSWORD`
   environment variable.

7. Run the Spring Boot application. Hibernate automatically
   creates or updates the required database tables.

8. Verify the tables.

   ```sql
   SHOW TABLES;
   ```

9. Insert sample bus records into the buses table before
   searching for available buses.

## Environment Variables

| Variable | Description |
|----------|-------------|
| DB_URL | MySQL database connection URL |
| DB_USERNAME | MySQL database username |
| DB_PASSWORD | MySQL database password |
| PORT | Application server port |

Database passwords and sensitive credentials should not be
hardcoded or uploaded to GitHub.

## How to Run

### Prerequisites

- JDK 17 or compatible newer version
- MySQL Server
- Maven or Maven Wrapper
- Eclipse IDE
- Git

### Steps

1. Clone the repository.

   ```bash
   git clone https://github.com/manjubhadrashetti2005/Bus-Travel-Booking-Management.git
   ```

2. Open Eclipse IDE.

3. Select File > Import > Maven > Existing Maven Projects.

4. Select the folder containing the project's `pom.xml` file.

5. Configure the MySQL database.

6. Set the required database environment variables.

7. Run `BusTravelBookingApplication.java` as a Java Application
   or Spring Boot Application.

8. Alternatively, run the project using Maven.

   ```bash
   mvn spring-boot:run
   ```

9. Open the browser and visit:

   http://localhost:8080

## API Endpoints

### Booking Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/bus-bookings` | Get all bookings |
| GET | `/api/v1/bus-bookings/{id}` | Get booking by ID |
| POST | `/api/v1/bus-bookings` | Create a new booking |
| PUT | `/api/v1/bus-bookings/{id}` | Update an existing booking |
| DELETE | `/api/v1/bus-bookings/{id}` | Cancel a booking |

### Booking Reports

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/bus-bookings/reports/route?source=VALUE&dest=VALUE` | Filter bookings by route |
| GET | `/api/v1/bus-bookings/reports/date?travelDate=YYYY-MM-DD` | Filter bookings by travel date |
| GET | `/api/v1/bus-bookings/reports/passenger?passengerName=VALUE` | Filter bookings by passenger name |

### Bus Search and Seat Availability

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/v1/buses/search?source=VALUE&destination=VALUE` | Search available buses |
| GET | `/api/v1/bus-bookings/booked-seats?busNumber=VALUE&travelDate=YYYY-MM-DD` | Get booked seat numbers |

## HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 OK | Request completed successfully |
| 201 Created | Booking created successfully |
| 204 No Content | Booking cancelled successfully |
| 400 Bad Request | Invalid input or validation failure |
| 404 Not Found | Requested resource not found |

## Core Modules

### 1. Bus Search

Allows passengers to search for available buses based on
source and destination.

### 2. Seat Selection

Displays available and booked seats for the selected bus
and travel date. Booked seats cannot be selected.

### 3. Ticket Booking

Allows passengers to enter their details, select an available
seat and confirm a reservation.

### 4. Booking Management

Allows users to view, update and cancel existing reservations.

### 5. Booking Reports

Generates booking reports based on route, travel date
and passenger name.

### 6. Duplicate Booking Prevention

Prevents multiple reservations for the same bus, travel date
and seat number using application-level validation and
a database unique constraint.

## Live Demo

Cloud Platform: Railway

Deployed Website: [BusGo - Live Application](YOUR_RAILWAY_URL)

## Author

- Name: Manju Bhadrashetti
- USN: YOUR_USN
- Roll Number: 60
- Department: Computer Science and Engineering
- Institution: Alva's Institute of Engineering and Technology

## Conclusion

The Bus Travel Booking Management System simplifies the
process of searching buses, selecting seats and managing
ticket reservations.

The project demonstrates the practical implementation of
full-stack web development using Spring Boot, REST APIs,
MySQL and frontend technologies.

<img width="1897" height="966" alt="image1" src="https://github.com/user-attachments/assets/14a90085-6855-4cff-bf3a-86286779281d" />

<img width="1571" height="955" alt="image2" src="https://github.com/user-attachments/assets/85d047a5-1eaf-46d1-b9e0-646513d81821" />

<img width="1906" height="835" alt="image3" src="https://github.com/user-attachments/assets/b010a0c6-b135-4440-9321-2b41735fd186" />

<img width="1867" height="837" alt="image4" src="https://github.com/user-attachments/assets/81e03b8c-17a0-4870-8e43-d196360cf541" />

<img width="1901" height="967" alt="image5" src="https://github.com/user-attachments/assets/3cfad0c1-8aea-409d-8d98-0799e19d4a41" />


<img width="1916" height="931" alt="image6" src="https://github.com/user-attachments/assets/407321a0-20e8-4016-afad-af2d3e062ac1" />





