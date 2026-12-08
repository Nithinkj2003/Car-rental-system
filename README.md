# Car Rental System

A backend REST API for a car rental application, built with Spring Boot, Spring Data JPA, and MySQL.

## Technology Stack

- Java 17
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- Spring Security
- Bean Validation
- MySQL
- Maven
- Lombok

## Project Structure

```text
src/main/java/com/carrental/
├── config/       # Application configuration
├── controller/   # REST endpoints
├── entity/       # JPA entities
├── enums/        # Domain enums
├── repository/   # Spring Data repositories
└── service/      # Business logic
```

## Main Modules

- Users
- Companies
- Vehicle variants
- Cars
- Bookings
- Payments

## REST API Endpoints

| Resource | Method | Endpoint | Purpose |
|---|---|---|---|
| Users | POST | `/users` | Create a user |
| Users | GET | `/users` | List users |
| Users | GET | `/users/{id}` | Get a user by ID |
| Users | DELETE | `/users/{id}` | Delete a user |
| Companies | POST | `/companies` | Create a company |
| Companies | GET | `/companies` | List companies |
| Variants | POST | `/variants` | Create a vehicle variant |
| Variants | GET | `/variants` | List variants |
| Cars | POST | `/cars` | Create a car |
| Cars | GET | `/cars` | List cars |
| Bookings | POST | `/bookings` | Create a booking |
| Bookings | GET | `/bookings` | List bookings |
| Payments | POST | `/payments` | Create a payment |
| Payments | GET | `/payments` | List payments |

## Booking Logic

The booking service retrieves the selected car, checks that its availability status is `AVAILABLE`, calculates the rental amount from the rental duration and the car's daily rent, updates the car status to `BOOKED`, and saves the booking.

## Prerequisites

- JDK 17
- MySQL Server
- Maven (or use the included Maven wrapper)

## Database Setup

Create the database in MySQL:

```sql
CREATE DATABASE car_rental_db;
```

Configure the database connection using environment variables:

- `DB_URL` (default: `jdbc:mysql://localhost:3306/car_rental_db`)
- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD` (no default password)

Do not commit real database passwords or other credentials to source control.

## Run the Application

On Windows:

```bat
mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

The application is configured to run on port `8080`.

## Notes

- This repository contains the backend only; no frontend is included.
- The current security configuration permits all HTTP requests. Authentication and authorization should be configured before using this application in a production environment.
- Hibernate schema generation is configured with `ddl-auto=update`, which is convenient for local development. Review the schema-management strategy before production deployment.
