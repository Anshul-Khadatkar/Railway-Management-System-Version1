# API Gateway - Railway Reservation System

## Overview

This is the API Gateway for the Railway Reservation System microservices architecture. It provides a single entry point for all client requests and routes them to the appropriate microservices using Spring Cloud Gateway and Eureka Service Discovery.

## Features

- **Service Discovery**: Automatically discovers and routes to services registered with Eureka
- **Load Balancing**: Built-in load balancing using Ribbon
- **Request Logging**: Global filter that logs all incoming requests and outgoing responses
- **Health Monitoring**: Actuator endpoints for monitoring gateway health
- **Auto Route Discovery**: Automatically creates routes for new services registered in Eureka

## Configuration

- **Port**: 8080
- **Eureka Server**: http://localhost:8761/eureka/

## Supported Routes

| Service           | Path Pattern         | Target Service           |
| ----------------- | -------------------- | ------------------------ |
| User Service      | `/api/users/**`      | `lb://USER-SERVICE`      |
| Station Service   | `/api/stations/**`   | `lb://STATION-SERVICE`   |
| Train Service     | `/api/trains/**`     | `lb://TRAIN-SERVICE`     |
| Route Service     | `/api/routes/**`     | `lb://ROUTE-SERVICE`     |
| Booking Service   | `/api/bookings/**`   | `lb://BOOKING-SERVICE`   |
| Passenger Service | `/api/passengers/**` | `lb://PASSENGER-SERVICE` |
| Payment Service   | `/api/payments/**`   | `lb://PAYMENT-SERVICE`   |

## Example Requests

```bash
# User login
GET http://localhost:8080/api/users/login

# Get all stations
GET http://localhost:8080/api/stations

# Get all trains
GET http://localhost:8080/api/trains

# Create booking
POST http://localhost:8080/api/bookings

# Process payment
POST http://localhost:8080/api/payments
```

## Monitoring Endpoints

- Gateway Health: `http://localhost:8080/actuator/health`
- Gateway Routes: `http://localhost:8080/actuator/gateway/routes`
- Service Info: `http://localhost:8080/actuator/info`

## Running the Gateway

1. Ensure Eureka Server is running on port 8761
2. Run the API Gateway: `mvn spring-boot:run`
3. The gateway will be available at `http://localhost:8080`

## Project Structure

```
api-gateway/
├── src/main/java/com/railway/api_gateway/
│   ├── config/
│   │   └── GatewayConfig.java          # Route configuration
│   ├── controller/
│   │   └── GatewayController.java      # Health check endpoints
│   ├── filters/
│   │   └── GlobalLoggingFilter.java    # Request/response logging
│   └── ApiGatewayApplication.java      # Main application class
├── src/main/resources/
│   └── application.yml                 # Application configuration
└── pom.xml                            # Maven dependencies
```
