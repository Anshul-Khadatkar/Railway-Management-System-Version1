# Station Service API Testing Guide

## 🚀 Quick Start

Your Station Service is running on: **http://localhost:8083**

## 📁 Postman Collection

**File Created**: `Station-Service-API.postman_collection.json`

### How to Import in Postman:

1. Open Postman
2. Click **Import** button (top left)
3. Select **File** tab
4. Choose the `Station-Service-API.postman_collection.json` file
5. Click **Import**

## 🧪 API Endpoints to Test

### 1. Get All Stations

```
GET http://localhost:8083/api/stations
```

**Expected**: List of 5 sample stations (CSMT, PUNE, NDLS, BCT, SURAT)

### 2. Get Station by Code

```
GET http://localhost:8083/api/stations/CSMT
GET http://localhost:8083/api/stations/PUNE
GET http://localhost:8083/api/stations/NDLS
```

**Expected**: Single station object with details

### 3. Get Station by Invalid Code

```
GET http://localhost:8083/api/stations/INVALID
```

**Expected**: 404 error with proper error message

### 4. Create New Station

```
POST http://localhost:8083/api/stations
Content-Type: application/json

{
    "stationCode": "BOM",
    "stationName": "Mumbai Airport",
    "city": "Mumbai",
    "state": "Maharashtra"
}
```

**Expected**: 201 Created with station details including generated ID

### 5. Get Stations by City

```
GET http://localhost:8083/api/stations/city/Mumbai
GET http://localhost:8083/api/stations/city/Pune
GET http://localhost:8083/api/stations/city/Surat
```

**Expected**: Array of stations in that city

### 6. Get Stations by Non-existent City

```
GET http://localhost:8083/api/stations/city/NonExistentCity
```

**Expected**: Empty array []

## 🔍 Sample Test Data

### Pre-loaded Stations:

1. **CSMT** - Chhatrapati Shivaji Maharaj Terminus (Mumbai, Maharashtra)
2. **PUNE** - Pune Junction (Pune, Maharashtra)
3. **NDLS** - New Delhi Railway Station (New Delhi, Delhi)
4. **BCT** - Mumbai Central (Mumbai, Maharashtra)
5. **SURAT** - Surat Railway Station (Surat, Gujarat)

### Additional Test Stations to Create:

```json
{
  "stationCode": "KOAA",
  "stationName": "Kolkata Airport",
  "city": "Kolkata",
  "state": "West Bengal"
}
```

```json
{
  "stationCode": "SBC",
  "stationName": "Bangalore City Junction",
  "city": "Bangalore",
  "state": "Karnataka"
}
```

## ✅ Expected Responses

### Success Response (GET All):

```json
[
  {
    "id": 1,
    "stationCode": "CSMT",
    "stationName": "Chhatrapati Shivaji Maharaj Terminus",
    "city": "Mumbai",
    "state": "Maharashtra"
  }
]
```

### Success Response (POST Create):

```json
{
  "id": 6,
  "stationCode": "BOM",
  "stationName": "Mumbai Airport",
  "city": "Mumbai",
  "state": "Maharashtra"
}
```

### Error Response (404):

```json
{
  "timestamp": "2026-03-07T18:30:00.123",
  "status": 404,
  "error": "Station Not Found",
  "message": "Station not found with code: INVALID"
}
```

## 🛠️ Manual Testing with cURL

If you prefer command line testing:

```bash
# Get all stations
curl http://localhost:8083/api/stations

# Get specific station
curl http://localhost:8083/api/stations/CSMT

# Create new station
curl -X POST http://localhost:8083/api/stations \
  -H "Content-Type: application/json" \
  -d '{
    "stationCode": "BOM",
    "stationName": "Mumbai Airport",
    "city": "Mumbai",
    "state": "Maharashtra"
  }'

# Get stations by city
curl http://localhost:8083/api/stations/city/Mumbai
```

## 🎯 Testing Checklist

- [ ] Service starts successfully on port 8083
- [ ] Database connection works
- [ ] Sample data is loaded (5 stations)
- [ ] GET /api/stations returns all stations
- [ ] GET /api/stations/{code} returns specific station
- [ ] GET /api/stations/{invalid} returns 404 error
- [ ] POST /api/stations creates new station
- [ ] GET /api/stations/city/{city} filters by city
- [ ] All responses have proper JSON format
- [ ] Error responses have proper structure
- [ ] Service registers with Eureka (if running)

## 🚨 Troubleshooting

**Service not starting?**

- Check if MySQL is running on localhost:3306
- Verify database `stationdb` exists
- Check if port 8083 is available

**Database errors?**

- Ensure MySQL credentials (root/root) are correct
- Check if `stationdb` database exists

**API not responding?**

- Verify service started successfully
- Check logs for any errors
- Ensure you're using correct port (8083)
