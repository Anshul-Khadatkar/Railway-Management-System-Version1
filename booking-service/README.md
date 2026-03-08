# Booking Service

## Overview

The Booking Service is a core microservice in the Railway Reservation System responsible for managing train ticket bookings. It follows proper microservice architecture principles by communicating with other services through Feign clients and maintaining its own database.

## Architecture

### Database

- **Database Name**: bookingdb
- **Technology**: MySQL 8
- **ORM**: Spring Data JPA with Hibernate

### Microservice Communication

The Booking Service communicates with the following services:

1. **Passenger Service** - Creates and retrieves passenger information
2. **Train Service** - Validates train existence
3. **Route Service** - Verifies route between stations
4. **Payment Service** - Processes payments

### Key Design Principles

- **Database per Service**: Booking service owns bookingdb exclusively
- **No Local Passenger Storage**: Passenger data is managed by passenger-service
- **Service Discovery**: Uses Eureka for service registration and discovery
- **API Gateway**: All external requests route through the API Gateway

## Features

### Booking Creation Flow

1. Validate passenger count (1-6 passengers)
2. Verify train exists via Train Service
3. Verify route exists via Route Service
4. Generate unique 10-digit PNR
5. Create booking with PENDING status
6. Save booking to database
7. Create passengers via Passenger Service
8. Initiate payment via Payment Service
9. Update booking status to CONFIRMED or FAILED

### Booking Status

- PENDING - Initial state when booking is created
- CONFIRMED - Payment successful
- CANCELLED - Booking cancelled by user
- FAILED - Payment or passenger creation failed

## API Endpoints

### 1. Create Booking

POST /api/bookings

### 2. Get Booking by PNR

GET /api/bookings/pnr/{pnr}

### 3. Get Bookings by User ID

GET /api/bookings/user/{userId}

### 4. Cancel Booking

DELETE /api/bookings/{pnr}

## Configuration

server:
port: 8083

spring:
application:
name: booking-service
datasource:
url: jdbc:mysql://localhost:3306/bookingdb
username: root
password: root

## Running the Service

### Prerequisites

1. Java 17 or higher
2. Maven 3.6+
3. MySQL 8.0+
4. Eureka Server running on port 8761
5. Other dependent services (passenger, train, route, payment)

### Steps

1. Create the database: CREATE DATABASE bookingdb;
2. Build: ./mvnw clean install
3. Run: ./mvnw spring-boot:run

The service will start on port 8083.

## Testing

### Using Postman

Import the Booking-Service-API.postman_collection.json file.

### Using Swagger UI

http://localhost:8083/swagger-ui.html

### Health Check

http://localhost:8083/actuator/health

## Exception Handling

- BookingNotFoundException
- InvalidPassengerCountException
- TrainNotFoundException
- RouteNotFoundException
- PaymentFailedException
- PassengerServiceUnavailableException

## Testing Without Payment Service

### Quick Answer: YES! You can test the booking service without the payment service.

I've created a complete mock configuration that allows independent testing:

### What's Available

1. **Test Profile** (`application-test.yml`) - Uses H2 database, disables Eureka
2. **Mock Configuration** (`TestConfig.java`) - Mocks all external service clients
3. **Unit Tests** (`BookingServiceTest.java`) - Comprehensive test coverage

### Testing Options

#### Option 1: Run Unit Tests (Recommended)

```bash
cd booking-service
mvn test
```

#### Option 2: Start Service for Manual Testing

```bash
mvn spring-boot:run -Dspring.profiles.active=test
```

#### Option 3: Use Postman/cURL

With test profile active, all external services are mocked:

```bash
curl -X POST http://localhost:8086/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "trainId": 1,
    "sourceStation": "Delhi",
    "destinationStation": "Mumbai",
    "journeyDate": "2026-03-15",
    "passengers": [
      {
        "name": "John Doe",
        "age": 30,
        "gender": "MALE"
      }
    ]
  }'
```

### What's Mocked in Test Mode

- ✅ **PaymentServiceClient**: Always returns successful payment
- ✅ **TrainServiceClient**: Always finds trains
- ✅ **RouteServiceClient**: Always verifies routes as valid
- ✅ **PassengerServiceClient**: Creates mock passenger records

### Available Test Endpoints

- **Swagger UI**: http://localhost:8086/swagger-ui.html
- **H2 Console**: http://localhost:8086/h2-console (JDBC URL: jdbc:h2:mem:testdb)
- **Health Check**: http://localhost:8086/actuator/health

This setup allows you to test all booking functionality without external dependencies!
