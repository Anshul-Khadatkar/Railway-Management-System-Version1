# How to Run Eureka Server and User Service

## Prerequisites

Before running the services, ensure you have:

1. ✅ **Java 17** installed

   ```bash
   java -version
   ```

2. ✅ **Maven** installed (or use the included Maven wrapper)

   ```bash
   mvn -version
   ```

3. ✅ **MySQL Server** running
   - Default port: 3306
   - Username: root
   - Password: root

## Step 1: Setup MySQL Database

Open MySQL command line or MySQL Workbench and create the database:

```sql
CREATE DATABASE userdb;
```

Verify the database was created:

```sql
SHOW DATABASES;
```

## Step 2: Start Eureka Server (Service Registry)

The Eureka Server MUST be started first because all other services register with it.

### Option A: Using Maven Wrapper (Recommended)

**Windows (PowerShell/CMD):**

```bash
cd eureka-server
./mvnw spring-boot:run
```

**Windows (Git Bash):**

```bash
cd eureka-server
./mvnw spring-boot:run
```

### Option B: Using Maven

```bash
cd eureka-server
mvn spring-boot:run
```

### Option C: Build and Run JAR

```bash
cd eureka-server
./mvnw clean package
java -jar target/eureka-server-0.0.1-SNAPSHOT.jar
```

### Verify Eureka Server is Running

1. Wait for the console to show:

   ```
   Started EurekaServerApplication in X seconds
   ```

2. Open browser and go to:

   ```
   http://localhost:8761
   ```

3. You should see the Eureka Dashboard with no instances registered yet.

**Eureka Server Details:**

- Port: 8761
- URL: http://localhost:8761
- Status: Should show "UP"

## Step 3: Start User Service

Once Eureka Server is running, start the User Service in a NEW terminal.

### Option A: Using Maven Wrapper (Recommended)

**Open a NEW terminal/command prompt:**

```bash
cd user-service
./mvnw spring-boot:run
```

### Option B: Using Maven

```bash
cd user-service
mvn spring-boot:run
```

### Option C: Build and Run JAR

```bash
cd user-service
./mvnw clean package
java -jar target/user-service-0.0.1-SNAPSHOT.jar
```

### Verify User Service is Running

1. Wait for the console to show:

   ```
   Started UserServiceApplication in X seconds
   ```

2. Check Eureka Dashboard:
   - Go to http://localhost:8761
   - Under "Instances currently registered with Eureka"
   - You should see **USER-SERVICE** listed

3. Access Swagger UI:

   ```
   http://localhost:8081/swagger-ui.html
   ```

4. Test health endpoint:
   ```
   http://localhost:8081/actuator/health
   ```

**User Service Details:**

- Port: 8081
- Service Name: user-service
- Swagger: http://localhost:8081/swagger-ui.html
- Registered with Eureka: ✅

## Step 4: Test the User Service

### Using Swagger UI (Easiest)

1. Open: http://localhost:8081/swagger-ui.html

2. Test Registration:
   - Expand `POST /auth/register`
   - Click "Try it out"
   - Enter:
     ```json
     {
       "name": "Test User",
       "email": "test@example.com",
       "password": "password123"
     }
     ```
   - Click "Execute"
   - You should get a JWT token in response

3. Test Login:
   - Expand `POST /auth/login`
   - Click "Try it out"
   - Enter:
     ```json
     {
       "email": "test@example.com",
       "password": "password123"
     }
     ```
   - Click "Execute"
   - Copy the token from response

4. Authorize in Swagger:
   - Click the "Authorize" button (lock icon)
   - Enter: `Bearer <your-token>`
   - Click "Authorize"

5. Test Protected Endpoints:
   - Try `GET /users/profile`
   - Should return your user details

### Using cURL or Postman

**Register:**

```bash
curl -X POST http://localhost:8081/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "password123"
  }'
```

**Login:**

```bash
curl -X POST http://localhost:8081/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

**Get Profile (use token from login):**

```bash
curl -X GET http://localhost:8081/users/profile \
  -H "Authorization: Bearer <your-jwt-token>"
```

## Running Order Summary

```
1. MySQL Server (must be running)
   ↓
2. Eureka Server (port 8761)
   ↓
3. User Service (port 8081)
```

## Troubleshooting

### Issue: Eureka Server won't start

**Check if port 8761 is already in use:**

```bash
# Windows
netstat -ano | findstr :8761

# If port is in use, kill the process or change the port in application.yml
```

### Issue: User Service can't connect to Eureka

**Error:** `Connection refused: connect`

**Solution:**

- Make sure Eureka Server is running first
- Check Eureka URL in user-service/application.yml:
  ```yaml
  eureka:
    client:
      service-url:
        defaultZone: http://localhost:8761/eureka/
  ```

### Issue: User Service can't connect to MySQL

**Error:** `Communications link failure`

**Solution:**

1. Verify MySQL is running
2. Check database exists: `SHOW DATABASES;`
3. Verify credentials in application.yml
4. Test connection:
   ```bash
   mysql -u root -p
   # Enter password: root
   USE userdb;
   ```

### Issue: Port 8081 already in use

**Solution:**

```bash
# Windows - Find and kill process
netstat -ano | findstr :8081
taskkill /PID <process-id> /F

# Or change port in user-service/application.yml
server:
  port: 8082
```

## Stopping Services

### Graceful Shutdown

Press `Ctrl + C` in each terminal window

### Force Stop (Windows)

```bash
# Find Java processes
tasklist | findstr java

# Kill specific process
taskkill /PID <process-id> /F
```

## Quick Start Script (Windows)

Create a file `start-services.bat`:

```batch
@echo off
echo Starting Eureka Server...
start cmd /k "cd eureka-server && mvnw spring-boot:run"

echo Waiting 30 seconds for Eureka to start...
timeout /t 30

echo Starting User Service...
start cmd /k "cd user-service && mvnw spring-boot:run"

echo.
echo Services are starting...
echo Eureka Dashboard: http://localhost:8761
echo User Service Swagger: http://localhost:8081/swagger-ui.html
```

Run: `start-services.bat`

## Verification Checklist

- [ ] MySQL is running and `userdb` database exists
- [ ] Eureka Server started successfully on port 8761
- [ ] Eureka Dashboard accessible at http://localhost:8761
- [ ] User Service started successfully on port 8081
- [ ] USER-SERVICE appears in Eureka Dashboard
- [ ] Swagger UI accessible at http://localhost:8081/swagger-ui.html
- [ ] Can register a new user via Swagger
- [ ] Can login and receive JWT token
- [ ] Can access protected endpoints with JWT token

## Next Steps

Once both services are running:

1. Create an admin user manually in the database
2. Test all API endpoints
3. Start other microservices (booking, passenger, payment)
4. Start API Gateway to route requests
