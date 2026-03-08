son
{
    "stationId": 5,
    "stopOrder": 1,
    "distanceFromSource": 692.0
}
```

## Prerequisites

1. Route Service running on port 8085
2. MySQL database 'railway_routes' available
3. Service should be accessible at http://localhost:8085

## API Documentation

Access Swagger UI at: http://localhost:8085/swagger-ui.htmlcreating second route

## Running Tests

### Run All Tests
1. Right-click on collection name
2. Select "Run collection"
3. Click "Run Route Service API"

### Run Individual Tests
1. Select any request
2. Click "Send"
3. View results in "Test Results" tab

## Sample Data

### Create Route Request
```json
{
    "routeName": "Mumbai-Delhi Express",
    "sourceStationId": 1,
    "destinationStationId": 2,
    "totalDistance": 1384.0
}
```

### Add Station Request
```js
- Tests validation with invalid data

### 3. Add Stations
- POST /api/routes/{routeId}/stations
- Adds intermediate stations to routes
- Tests error handling for non-existent routes

### 4. Get Route Data
- GET /api/routes/{routeId}
- GET /api/routes/{routeId}/stations
- Retrieves route and station information

## Environment Variables

The collection uses these variables:
- base_url: http://localhost:8085
- route_id_1: Auto-populated after creating first route
- route_id_2: Auto-populated after n Import

1. Open Postman
2. Click "Import" button
3. Select the file: `Route-Service-API.postman_collection.json`
4. Collection will be imported with all test cases

## Test Scenarios Included

### 1. Health Check
- GET /actuator/health
- Verifies service is running

### 2. Create Routes
- POST /api/routes
- Creates Mumbai-Delhi and Chennai-Bangalore route# Route Service API Testing Guide

## Postman Collectio