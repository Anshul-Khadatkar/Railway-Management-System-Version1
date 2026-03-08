@echo off
echo ========================================
echo Railway Reservation System
echo Starting Microservices...
echo ========================================
echo.

echo [1/2] Starting Eureka Server on port 8761...
start "Eureka Server" cmd /k "cd eureka-server && mvnw spring-boot:run"

echo Waiting 30 seconds for Eureka Server to initialize...
timeout /t 30 /nobreak

echo.
echo [2/2] Starting User Service on port 8081...
start "User Service" cmd /k "cd user-service && mvnw spring-boot:run"

echo.
echo ========================================
echo Services are starting...
echo ========================================
echo.
echo Eureka Dashboard: http://localhost:8761
echo User Service Swagger: http://localhost:8081/swagger-ui.html
echo.
echo Press any key to open Eureka Dashboard...
pause > nul
start http://localhost:8761
