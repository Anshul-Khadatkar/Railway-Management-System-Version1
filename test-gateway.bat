@echo off
echo Testing API Gateway Routes...
echo.

echo 1. Testing Gateway Health:
curl -s http://localhost:8080/ || echo "Gateway not responding"
echo.

echo 2. Testing Actuator Health:
curl -s http://localhost:8080/actuator/health || echo "Actuator not responding"
echo.

echo 3. Testing Gateway Routes:
curl -s http://localhost:8080/actuator/gateway/routes || echo "Routes endpoint not responding"
echo.

echo 4. Testing User Service Route (will fail - service not running):
curl -s http://localhost:8080/api/users/test || echo "Expected: User service not available"
echo.

echo 5. Testing Station Service Route (will fail - service not running):
curl -s http://localhost:8080/api/stations || echo "Expected: Station service not available"
echo.

echo Testing complete!
pause