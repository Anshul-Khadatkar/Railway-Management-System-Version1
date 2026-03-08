nger records

This allows you to test all booking functionality without external dependencies!rom create booking response
- PNRs are unique 10-digit numbers generated automatically

**Validation errors?**
- Check JSON format is correct
- Ensure gender values are: "MALE", "FEMALE", or "OTHER"
- Verify age is between 1-120
- Name should be 2-100 characters

## What's Mocked in Test Mode

- ✅ Payment Service: Always returns successful payment
- ✅ Train Service: Always finds trains (any trainId works)
- ✅ Route Service: Always validates routes (any stations work)
- ✅ Passenger Service: Creates mock passeNR**: Retrieves correct booking details  
✅ **Get by User**: Returns user's bookings  
✅ **Maximum Passengers**: Accepts 6 passengers  
✅ **Cancel Booking**: Changes status to CANCELLED  
✅ **Validation**: Rejects invalid data with proper error messages  

## Troubleshooting

**Service not responding?**
- Ensure service is running: `./mvnw spring-boot:run -Dspring.profiles.active=test`
- Check port 8086 is not in use
- Verify test profile is active in logs

**PNR not found?**
- Use the actual PNR returned f- "Maximum 6 passengers allowed per booking"

**3. Test Invalid Gender**
```json
{
  "userId": 1,
  "trainId": 1,
  "sourceStation": "Delhi",
  "destinationStation": "Mumbai",
  "journeyDate": "2026-04-15",
  "passengers": [
    {
      "name": "John Doe",
      "age": 30,
      "gender": "INVALID"
    }
  ]
}
```
Expected: 400 Bad Request - Validation error

## Expected Test Results Summary

✅ **Health Check**: Service is UP and running  
✅ **Create Booking**: Returns PNR and CONFIRMED status  
✅ **Get by PserId": 1,
  "trainId": 1,
  "sourceStation": "Delhi",
  "destinationStation": "Mumbai",
  "journeyDate": "2026-04-15",
  "passengers": [
    {"name": "P1", "age": 25, "gender": "MALE"},
    {"name": "P2", "age": 25, "gender": "MALE"},
    {"name": "P3", "age": 25, "gender": "MALE"},
    {"name": "P4", "age": 25, "gender": "MALE"},
    {"name": "P5", "age": 25, "gender": "MALE"},
    {"name": "P6", "age": 25, "gender": "MALE"},
    {"name": "P7", "age": 25, "gender": "MALE"}
  ]
}
```
Expected: 400 Bad Request e: 200 OK with success message
5. Verify cancellation by getting the booking again - status should be "CANCELLED"

## Additional Test Scenarios

### Test Invalid Data

Create custom requests to test validation:

**1. Test Empty Passengers**
```json
{
  "userId": 1,
  "trainId": 1,
  "sourceStation": "Delhi",
  "destinationStation": "Mumbai",
  "journeyDate": "2026-04-15",
  "passengers": []
}
```
Expected: 400 Bad Request - "At least one passenger is required"

**2. Test Too Many Passengers**
```json
{
  "uthe booking you created

### Step 6: Test Maximum Passengers

**Test: Create Booking - Maximum Passengers**
1. Select **"Create Booking - Maximum Passengers"** request
2. This tests the 6-passenger limit
3. Click **Send**
4. Expected Response: Successful booking with 6 passengers
5. Total fare should be 3000.0 (6 × 500)

### Step 7: Cancel a Booking

**Test: Cancel Booking**
1. Select **"Cancel Booking"** request
2. Replace `1234567890` with a PNR from previous bookings
3. Click **Send**
4. Expected Respons*
1. Select **"Get Booking by PNR"** request
2. Replace `1234567890` in the URL with the actual PNR from Step 3
3. URL should look like: `http://localhost:8086/api/bookings/pnr/YOUR_PNR`
4. Click **Send**
5. Expected Response: Same booking details as created

### Step 5: Get All Bookings for a User

**Test: Get Bookings by User ID**
1. Select **"Get Bookings by User ID"** request
2. URL is already set to user ID 1: `http://localhost:8086/api/bookings/user/1`
3. Click **Send**
4. Expected Response: Array containing    }
   ```
3. Click **Send**
4. Expected Response (Status: 201 Created):
   ```json
   {
     "pnr": "1234567890",
     "bookingId": 1,
     "status": "CONFIRMED",
     "trainId": 1,
     "sourceStation": "Delhi",
     "destinationStation": "Mumbai",
     "journeyDate": "2026-04-15",
     "totalFare": 1000.0,
     "passengerCount": 2,
     "passengers": [...]
   }
   ```
5. **Important**: Copy the PNR number from the response for next tests!

### Step 4: Retrieve Booking by PNR

**Test: Get Booking by PNR*Create Your First Booking

**Test: Create Booking**
1. Select **"Create Booking"** request
2. Review the request body (already configured):
   ```json
   {
     "userId": 1,
     "trainId": 1,
     "sourceStation": "Delhi",
     "destinationStation": "Mumbai",
     "journeyDate": "2026-04-15",
     "passengers": [
       {
         "name": "John Doe",
         "age": 30,
         "gender": "MALE"
       },
       {
         "name": "Jane Smith",
         "age": 28,
         "gender": "FEMALE"
       }
     ]
ort** button (top left)
3. Choose **File** tab
4. Select the file: `booking-service/Booking-Service-API.postman_collection.json`
5. Click **Import**

You'll see a collection named **"Booking Service API"** with 7 requests.

### Step 2: Verify Service is Running

**Test: Health Check**
1. Select **"Health Check"** request
2. Click **Send**
3. Expected Response:
   ```json
   {
     "status": "UP",
     "components": {
       "db": {"status": "UP"},
       "diskSpace": {"status": "UP"}
     }
   }
   ```

### Step 3: # Postman Testing Guide for Booking Service

## Prerequisites

1. **Start the Booking Service in Test Mode**
   ```bash
   cd booking-service
   ./mvnw spring-boot:run -Dspring.profiles.active=test
   ```
   
   The service will start on port **8086** with all external dependencies mocked.

2. **Install Postman**
   - Download from: https://www.postman.com/downloads/
   - Or use Postman web version

## Step-by-Step Testing Instructions

### Step 1: Import the Postman Collection

1. Open Postman
2. Click **Imp