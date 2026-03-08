# API Gateway Testing Checklist

## Prerequisites

- [ ] Eureka Server running on port 8761
- [ ] API Gateway running on port 8080

## Basic Functionality Tests

### 1. Gateway Health

- [ ] `GET http://localhost:8080/` - Should return gateway info
- [ ] `GET http://localhost:8080/health` - Should return {"status": "UP"}
- [ ] `GET http://localhost:8080/actuator/health` - Should show detailed health

### 2. Service Discovery

- [ ] Check Eureka dashboard at `http://localhost:8761`
- [ ] Verify API-GATEWAY is registered
- [ ] `GET http://localhost:8080/actuator/gateway/routes` - Should show all routes

### 3. Route Configuration

Verify these routes are configured (will return 503 until services are running):

- [ ] `GET http://localhost:8080/api/users/**` → USER-SERVICE
- [ ] `GET http://localhost:8080/api/stations/**` → STATION-SERVICE
- [ ] `GET http://localhost:8080/api/trains/**` → TRAIN-SERVICE
- [ ] `GET http://localhost:8080/api/routes/**` → ROUTE-SERVICE
- [ ] `GET http://localhost:8080/api/bookings/**` → BOOKING-SERVICE
- [ ] `GET http://localhost:8080/api/passengers/**` → PASSENGER-SERVICE
- [ ] `GET http://localhost:8080/api/payments/**` → PAYMENT-SERVICE

### 4. Load Balancing & Service Discovery

- [ ] Routes use `lb://SERVICE-NAME` format
- [ ] StripPrefix filter removes `/api` from forwarded requests
- [ ] Auto-discovery is enabled for new services

### 5. Logging & Monitoring

- [ ] Check console logs for request/response logging
- [ ] Verify GlobalLoggingFilter is working
- [ ] Actuator endpoints are accessible

## Expected Responses

### Successful Gateway Response:

```json
{
  "service": "API Gateway",
  "status": "UP",
  "timestamp": "2026-03-06T...",
  "message": "Railway Reservation System API Gateway is running"
}
```

### Service Not Available (Expected for now):

```
503 Service Unavailable
```

### Routes Response:

```json
[
  {
    "route_id": "user-service",
    "route_definition": {
      "id": "user-service",
      "predicates": [
        { "name": "Path", "args": { "_genkey_0": "/api/users/**" } }
      ],
      "filters": [{ "name": "StripPrefix", "args": { "_genkey_0": "1" } }],
      "uri": "lb://USER-SERVICE"
    }
  }
  // ... more routes
]
```

## Testing Commands

### Using curl:

```bash
# Basic health
curl http://localhost:8080/

# Detailed health
curl http://localhost:8080/actuator/health

# View routes
curl http://localhost:8080/actuator/gateway/routes

# Test routing (will fail until services exist)
curl http://localhost:8080/api/users/test
```

### Using PowerShell:

```powershell
# Basic health
Invoke-RestMethod http://localhost:8080/

# Test with error handling
try { Invoke-RestMethod http://localhost:8080/api/users/test } catch { $_.Exception.Message }
```

## Success Criteria

✅ Gateway starts without errors
✅ Registers with Eureka successfully  
✅ All routes are configured and visible
✅ Health endpoints respond correctly
✅ Logging filter captures requests
✅ Returns 503 for non-existent services (expected behavior)
