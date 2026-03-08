 test profile)
3. **Mock not working:** Ensure you're using the test profile: `-Dspring.profiles.active=test`

## What's Mocked

- **PaymentServiceClient**: Always returns successful payment
- **TrainServiceClient**: Always finds trains
- **RouteServiceClient**: Always verifies routes as valid
- **PassengerServiceClient**: Creates mock passenger records

This allows you to test all booking service functionality without external dependencies.n service calls will always find the train
- ✅ Route service calls will always verify routes
- ✅ Passenger service calls will create mock passengers
- ✅ All booking operations will work normally
- ✅ Database operations will use H2 in-memory database

## Swagger UI

Access the API documentation at:
http://localhost:8086/swagger-ui.html

## Troubleshooting

1. **Port already in use:** Change the port in application-test.yml
2. **Database connection issues:** Ensure MySQL is running or use H2 (already configured inocalhost:8086/api/bookings/{PNR}
```

#### 3. Get Bookings by User ID
```bash
curl -X GET http://localhost:8086/api/bookings/user/1
```

#### 4. Cancel Booking
```bash
curl -X DELETE http://localhost:8086/api/bookings/{PNR}
```

## Option 3: Integration Testing

### Run All Tests
```bash
cd booking-service
mvn clean test
```

### Run Specific Test Class
```bash
mvn test -Dtest=BookingServiceTest
```

## Expected Behavior

With the mock configuration:
- ✅ Payment service calls will always return success
- ✅ TraiH "Content-Type: application/json" \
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
        "gender": "Male",
        "idNumber": "ID123456"
      },
      {
        "name": "Jane Doe",
        "age": 28,
        "gender": "Female",
        "idNumber": "ID789012"
      }
    ]
  }'
```

#### 2. Get Booking by PNR
```bash
curl -X GET http://l-service
   mvn spring-boot:run -Dspring-boot.run.profiles=test
   ```

2. **Run unit tests with mocked dependencies:**
   ```bash
   mvn test
   ```

3. **Test via REST API:**
   The service will run on port 8086 with all external dependencies mocked.

## Option 2: Manual Testing with Postman/cURL

### Start the Service
```bash
cd booking-service
mvn spring-boot:run -Dspring-boot.run.profiles=test
```

### Test Endpoints

#### 1. Create a Booking
```bash
curl -X POST http://localhost:8086/api/bookings \
  -vice

## Overview
This guide shows you how to test the booking service independently without requiring the payment service to be running.

## Option 1: Using Mock Configuration (Recommended)

### Prerequisites
1. MySQL database running on localhost:3306 with database `bookingdb`
2. Java 17+ installed
3. Maven installed

### Steps to Test

1. **Start the booking service with test profile:**
   ```bash
   cd booking# Testing Booking Service Without Payment Ser