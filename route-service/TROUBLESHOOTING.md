tart the application: `mvn spring-boot:run`
4. Test with the new test endpoint first

### Logs to Check
- Look for "Started RouteServiceApplication" message
- Check for any bean creation errors
- Verify controller mappings are registered}
```

### Common Issues & Solutions

#### Database Connection Issues
- Ensure MySQL is running
- Create database: `CREATE DATABASE railway_routes;`
- Verify credentials in application.yml

#### Port Conflicts
- Check if port 8085 is available
- Change port in application.yml if needed

#### Eureka Registration Issues
- Eureka Server should be running on port 8761
- Service will still work without Eureka for API testing

### Restart Instructions
1. Stop the application
2. Clean and rebuild: `mvn clean compile`
3. Sst Basic Connectivity
```
GET http://localhost:8085/api/test/health
```
Expected Response:
```json
{
    "status": "UP",
    "service": "route-service",
    "message": "Route Service is running successfully"
}
```

#### 2. Test Actuator Health
```
GET http://localhost:8085/actuator/health
```

#### 3. Test Route Endpoints
```
POST http://localhost:8085/api/routes
Content-Type: application/json

{
    "routeName": "Test Route",
    "sourceStationId": 1,
    "destinationStationId": 2,
    "totalDistance": 100.0
# Route Service Troubleshooting Guide

## Issue: 500 Internal Server Error - "No static resource api/routes"

### Problem
Spring Boot is treating API endpoints as static resource requests instead of routing them to controllers.

### Solution Applied
1. **Updated application.yml** - Fixed database name and removed conflicting web configurations
2. **Added WebConfig.java** - Proper resource handler configuration
3. **Added TestController.java** - Simple test endpoint to verify routing

### Testing Steps

#### 1. Te