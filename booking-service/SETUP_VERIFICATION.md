# Booking Service - Setup Verification Guide

## Prerequisites Checklist

- [ ] Java 17 or higher installed
- [ ] Maven installed
- [ ] MySQL Server running
- [ ] Eureka Server running on port 8761
- [ ] Train Service running (for Feign client integration)
- [ ] Route Service running (for Feign client integration)
- [ ] Payment Service running (for Feign client integration)

## Database Setup

1. Start MySQL Server
2. Create the database:

```sql
CREATE DATABASE IF NOT EXISTS bookingdb;
USE bookingdb;
```

3. The application will auto-create tables on startup (ddl-auto: update)

## Build and Run

1. Navigate to booking-service directory:

```bash
cd booking-service
```

2. Clean and build the project:

```bash
./mvnw clean install
```

3. Run the application:

```bash
./mvnw spring-boot:run
```

4. Verify the service is running:

```bash
curl http://localhost:8083/actuator/health
```

Expected response:

```json
{
  "status": "UP"
}
```

## Verify Eureka Registration

1. Open browser and navigate to:

```
http://localhost:8761
```

2. Check that "BOOKING-SERVICE" appears in the registered instances list

## Test API Endpoints

### 1. Health Check

```bash
curl http://localhost:8083/actuator/health
```

### 2. Swagger UI

Open in browser:

```
http://localhost:8083/swagger-ui.html
```

### 3. Create Booking (requires other services running)

```bash
curl -X POST http://localhost:8083/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "trainId": 101,
    "sourceStation": "Delhi",
    "destinationStation": "Mumbai",
    "journeyDate": "2026-04-15",
    "passengers": [
      {
        "name": "John Doe",
        "age": 30,
        "gender": "Male"
      }
    ]
  }'
```

### 4. Get Booking by PNR

```bash
curl http://localhost:8083/api/bookings/pnr/{pnr}
```

### 5. Get Bookings by User ID

```bash
curl http://localhost:8083/api/bookings/user/1
```

### 6. Cancel Booking

```bash
curl -X DELETE http://localhost:8083/api/bookings/{pnr}
```

## Verify Database Tables

Connect to MySQL and verify tables were created:

```sql
USE bookingdb;
SHOW TABLES;
```

Expected tables:

- bookings
- passengers

Check table structure:

```sql
DESCRIBE bookings;
DESCRIBE passengers;
```

## Verify Logging

Check console logs for:

- [ ] Application started successfully
- [ ] Connected to MySQL database
- [ ] Registered with Eureka Server
- [ ] Feign clients initialized
- [ ] Swagger UI available

## Common Issues and Solutions

### Issue 1: Database Connection Failed

**Error:** `Communications link failure`

**Solution:**

- Verify MySQL is running
- Check database credentials in application.yml
- Ensure bookingdb database exists

### Issue 2: Eureka Registration Failed

**Error:** `Connection refused to Eureka Server`

**Solution:**

- Start Eureka Server first
- Verify Eureka is running on port 8761
- Check eureka.client.service-url in application.yml

### Issue 3: Feign Client Errors

**Error:** `Load balancer does not have available server`

**Solution:**

- Ensure train-service, route-service, and payment-service are running
- Verify all services are registered with Eureka
- Check service names match in @FeignClient annotations

### Issue 4: Port Already in Use

**Error:** `Port 8083 is already in use`

**Solution:**

- Stop any process using port 8083
- Or change the port in application.yml

## Validation Tests

### Test 1: Passenger Count Validation

Try creating booking with 0 passengers - should fail with 400 Bad Request

### Test 2: Maximum Passenger Limit

Try creating booking with 7 passengers - should fail with 400 Bad Request

### Test 3: Invalid Train ID

Try creating booking with non-existent trainId - should fail with 404 Not Found

### Test 4: Invalid Route

Try creating booking with invalid source/destination - should fail with 404 Not Found

### Test 5: Duplicate PNR

PNR should be unique for each booking (10-digit random number)

## Performance Verification

1. Check application startup time (should be < 30 seconds)
2. Verify API response times (should be < 2 seconds for normal operations)
3. Check database query performance in logs

## Security Checklist

- [ ] Database credentials are configurable
- [ ] No sensitive data in logs
- [ ] Input validation working correctly
- [ ] Exception handling returns appropriate status codes

## Integration Testing

Test the complete booking flow:

1. Create a booking → Should return CONFIRMED status with PNR
2. Retrieve booking by PNR → Should return booking details
3. Retrieve bookings by user ID → Should return list of bookings
4. Cancel booking → Should update status to CANCELLED

## Postman Collection

Import the Postman collection for easier testing:

```
booking-service/Booking-Service-API.postman_collection.json
```

## Success Criteria

✅ Service starts without errors
✅ Registers with Eureka Server
✅ Database tables created automatically
✅ All API endpoints accessible
✅ Swagger UI loads successfully
✅ Validation rules working correctly
✅ Exception handling returns proper responses
✅ Logging captures all important events
✅ Feign clients can communicate with other services
✅ PNR generation produces unique 10-digit numbers

## Next Steps

After verification:

1. Test integration with API Gateway
2. Perform load testing
3. Set up monitoring and alerting
4. Configure production database settings
5. Implement additional security measures
