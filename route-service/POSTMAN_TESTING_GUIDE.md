# Rout

## Overview
This guide explains how to import and use the Postman collection to test the Route Service API endpoints.

## Prerequisites
1. Route Service running on `http://localhost:8085`
2. MySQL Database `railway_routes` accessible
3. Eureka Server on `http://localhost:8761` (optional)
4. Postman application installed

## Import Instructions
1. Open Postman
2. Click Import (top left corner)
3. Select File and choose `Route-Servistman_collection.json`
4. Import the collection

## Collection Structure
The collection includes comprehensive test scenarios:

### Health Check
- Verify service is running
- Endpoint: `GET /actuator/health`

### Create Route Tests
- Valid route creation (Mumbai-Delhi, Chennai-Bangalore)
- Invalid data validation testing

### Add Station Tests
- Add intermediate stations to routes
- Error handling for non-existent routes
- Validation testing for invalid data

### Get Route Tests
- Retrieve complete route with stations
- 404 error handling for non-existent routes

### Get Stations Tests
- List all stations for a route
- Error handling tests

## Environment Variables
- `base_url`: http://localhost:8085
- `route_id_1`: Auto-set after creating first route


## Running Tests
### Individual Requests
1. Select request from collection
2. Click Send
3. Check Test Results tab

### Entire Collection
1. Click collection name
2. Click Run button
3. Select requests to run
4. View test results summary

## Sample Requests

### Create Route
```json
{
    "routeName": "Mumbai-Delhi Express",
    "sourceStationId": 1,
    "destinationStationId": 2,
    "totalDistance": 1384.0
}
```

### Add Station
```json
{
    "stationId": 5,
    "stopOrder": 1,
 "distanceFromSource": 692.0
}
```

## Expected Responses

### Route Response
```json
{
    "routeId": 1,
    "routeName": "Mumbai-Delhi Express",
    "sourceStationId": 1,
    "destinationStationId": 2,
    "totalDistance": 1384.0,
    "stations": []
}
```

### Error Response
```json
{
 ": "2024-03-08T10:30:00",
    "status": 404,
    "error": "Not Found",
    "message": "Route not found with ID: 999"
}
```

## Automated Tests
Each request includes tests that verify:
- Correct HTTP status codes
- Response structure validation
- Data integrity checks
- Error message validation

## Troubleshooting
1. **Connection Issues**: Ensure service runs on port 8085
2. **Database Errors**: Check MySQL and `railway_routes` database
3. **404 Errors**: Run Create Route requests first
4. **Valis**: Verify request body format

## API Documentation
- Swagger UI: `http://localhost:8085/swagger-ui.html`
- API Docs: `http://localhost:8085/api-docs`