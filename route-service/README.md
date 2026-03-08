# Route Service

Railway Management System - Route Service Microservice

## Overview

The Route Service is responsible for managing railway routes and their associated stations. It provides APIs to create routes, add stations to routes, and retrieve route information.

## Features

- Create new railway routes
- Add stations to existing routes with stop order and distance
- Retrieve route details with all stations
- Get stations for a specific route
- Eureka service discovery integration
- Swagger API documentation
- Global exception handling
- Input validation
- SLF4J logging

## API Endpoints

### Base URL: `/api/routes`

- **POST** `/api/routes` - Create a new route
- **POST** `/api/routes/{routeId}/stations` - Add station to route
- **GET** `/api/routes/{routeId}` - Get route by ID
- **GET** `/api/routes/{routeId}/stations` - Get stations by route

## Configuration

- **Port**: 8085
- **Database**: MySQL (routesdb)
- **Eureka Server**: http://localhost:8761/eureka
- **Swagger UI**: http://localhost:8085/swagger-ui.html

## Database Schema

### Routes Table

- routeId (Primary Key)
- routeName
- sourceStationId
- destinationStationId
- totalDistance

### Route Stations Table

- id (Primary Key)
- routeId
- stationId
- stopOrder
- distanceFromSource

## Running the Service

1. Ensure MySQL is running with `routesdb` database
2. Start Eureka Server on port 8761
3. Run the application: `mvn spring-boot:run`
4. Access Swagger UI at: http://localhost:8085/swagger-ui.html

## Dependencies

- Spring Boot 4.0.3
- Spring Data JPA
- Spring Web
- Spring Cloud Netflix Eureka Client
- MySQL Connector
- Springdoc OpenAPI (Swagger)
- Lombok
- Spring Boot Validation
