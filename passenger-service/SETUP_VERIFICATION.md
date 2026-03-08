8084
- Eureka Client: http://localhost:8761/eureka/
- Swagger UI: http://localhost:8084/swagger-ui.html

## Next Steps

1. Start MongoDB on localhost:27017
2. Run the application: `./mvnw spring-boot:run`
3. Test APIs using Swagger UI or Postman
4. Verify Eureka registration at http://localhost:8761- GET /api/passengers/{pnr} - Get passengers by PNR
- DELETE /api/passengers/{pnr} - Delete passengers by PNR

## Configuration ✅

- MongoDB URI: mongodb://localhost:27017/passengerdb
- Server Port: ation

## API Endpoints ✅

- POST /api/passengers - Save passenger details
ntegration with PassengerDocument
- ✅ Clean architecture with DTOs and service layer
- ✅ REST API endpoints (/api/passengers)
- ✅ Maximum 6 passengers validation
- ✅ SLF4J logging throughout service layer
- ✅ Custom exception handling
- ✅ Swagger/OpenAPI documentation
- ✅ Bean validation for all inputs
- ✅ Eureka client registra
│   └── config/
│       └── SwaggerConfig.java
```

## Features Implemented ✅

- ✅ MongoDB iassenger.java
│   │   └── PassengerDocument.java
│   ├── dto/
│   │   ├── PassengerRequestDTO.java
│   │   └── PassengerResponseDTO.java
│   ├── exception/
│   │   ├── PassengerException.java
│   │   ├── ErrorResponse.java
│   │   └── GlobalExceptionHandler.jav Verification

## Project Structure Created ✅

```
passenger-service/
├── src/main/java/com/railway/passenger_service/
│   ├── PassengerServiceApplication.java
│   ├── controller/
│   │   └── PassengerController.java
│   ├── service/
│   │   ├── PassengerService.java
│   │   └── PassengerServiceImpl.java
│   ├── repository/
│   │   └── PassengerRepository.java
│   ├── model/
│   │   ├── P# Passenger Service Setup