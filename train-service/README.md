# Train Service

A Spring Boot microservice for managing trains in the Railway Management System.

## Features

- Train management (CRUD operations)
- Train class management with different fare structures
- Search trains by source and destination stations
- Eureka service discovery integration
- MySQL database integration
- RESTful API design

## API Endpoints

### Create Train

```
POST /api/trains
Content-Type: application/json

{
  "trainNumber": "12345",
  "trainName": "Rajdhani Express",
  "sourceStation": "New Delhi",
  "destinationStation": "Mumbai Central",
  "classes": [
    {
      "classType": "1AC",
      "totalSeats": 50,
      "fare": 2500.0
    },
    {
      "classType": "2AC",
      "totalSeats": 100,
      "fare": 1800.0
    }
  ]
}
```

### Get All Trains

```
GET /api/trains
```

### Get Train by ID

```
GET /api/trains/{id}
```

### Search Trains

```
GET /api/trains/search?source=New Delhi&destination=Mumbai Central
```

## Configuration

The service runs on port 8082 and connects to MySQL database `traindb`.

## Database Schema

### trains table

- id (Primary Key)
- train_number (Unique)
- train_name
- source_station
- destination_station

### train_classes table

- id (Primary Key)
- class_type
- total_seats
- fare
- train_id (Foreign Key)

## Running the Service

1. Ensure MySQL is running with database `traindb`
2. Start Eureka Server on port 8761
3. Run the application: `mvn spring-boot:run`

The service will register with Eureka and be available at `http://localhost:8082`
