# Passenger Service

Smart Railway Reservation Systemassenger Service manages passenger details linked to PNR numbers.

## Features

- Save passenger details for a booking (PNR)
- Retrieve passengers by PNR  
- Delete passengers when booking is cancelled
- Maximum 6 passengers per booking
- MongoDB integration
- Swagger API documentation
- Input validation
- Comprehensive logging

## Technology Stack

- Spring Boot 4.0.3
- Spring Data MongoDB
- Lombok
- SLF4J Logger
- Bean Validation
- Swagger/OpenAPI (springdoc)
- MongoDB

## API Endpoints

### Base URL: `/api/passengers`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/passengers` | Save passenger details |
| GET | `/api/passengers/{pnr}` | Get passengers by PNR |
| DELETE | `/api/passengers/{pnr}` | Delete passengers by PNR |

## Configuration

### MongoDB Configuration
```yaml
spring:
  data:
    mongodb:
engerdb
```

### Server Configuration
- Port: 8084
- Eureka Client: Enabled (http://localhost:8761/eureka/)

## API Documentation

Swagger UI is available at: `http://localhost:8084/swagger-ui.html`

## Running the Service

1. Ensure MongoDB is running on localhost:27017
2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Access Swagger UI: http://localhost:8084/swagger-ui.html