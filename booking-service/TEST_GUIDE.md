  "idNumber": "ID123456"
      }
    ]
  }'
```

### Option 3: Use Swagger UI
Visit: http://localhost:8086/swagger-ui.html

## What Works Without Payment Service

✅ Create bookings (payment always succeeds)
✅ Retrieve bookings by PNR
✅ Get user bookings
✅ Cancel bookings
✅ All validation logic
✅ Database operations
✅ Business logic testing

The mock setup ensures all external service calls succeed, letting you focus on testing the booking service's core functionality.booking-service
mvn spring-boot:run -Dspring.profiles.active=test
```

Then test with cURL or Postman:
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
        "gender": "Male",
      nt (always returns success)
   - Mocks TrainServiceClient (always finds trains)
   - Mocks RouteServiceClient (always verifies routes)
   - Mocks PassengerServiceClient (creates mock passengers)

3. **Unit Tests** (`BookingServiceTest.java`)
   - Tests booking creation, retrieval, and cancellation
   - Uses mocked dependencies

## Testing Steps

### Option 1: Run Unit Tests (Fastest)
```bash
cd booking-service
mvn test
```

### Option 2: Start Service for Manual Testing
```bash
cd ck Answer: YES, you can test the booking service without the payment service!

I've created a mock configuration that allows you to test all booking functionality independently.

## What I've Set Up For You

1. **Test Profile Configuration** (`application-test.yml`)
   - Uses H2 in-memory database instead of MySQL
   - Disables Eureka service discovery
   - Optimized for testing

2. **Mock Configuration** (`TestConfig.java`)
   - Mocks PaymentServiceClie# Testing Booking Service Without Payment Service

## Qui