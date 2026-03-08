# Booking Service - Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Step 1: Database Setup (1 minute)

```bash
# Start MySQL and create database
mysql -u root -p
```

```sql
CREATE DATABASE bookingdb;
exit;
```

### Step 2: Start Dependencies (2 minutes)

Ensure these services are running:

- Eureka Server (port 8761)
- Train Service
- Route Service
- Payment Service

### Step 3: Run Booking Service (1 minute)

```bash
cd booking-service
./mvnw spring-boot:run
```

### Step 4: Verify (1 minute)

```bash
# Check health
curl http://localhost:8083/actuator/health

# Open Swagger UI
# Browser: http://localhost:8083/swagger-ui.html
```

## 📝 Quick Test

### Create a Booking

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

### Get Booking by PNR

```bash
curl http://localhost:8083/api/bookings/pnr/{YOUR_PNR}
```

## 🎯 Key Endpoints

| Method | Endpoint                    | Description    |
| ------ | --------------------------- | -------------- |
| POST   | /api/bookings               | Create booking |
| GET    | /api/bookings/pnr/{pnr}     | Get by PNR     |
| GET    | /api/bookings/user/{userId} | Get by user    |
| DELETE | /api/bookings/{pnr}         | Cancel booking |

## 📚 Documentation

- **Swagger UI**: http://localhost:8083/swagger-ui.html
- **API Docs**: http://localhost:8083/api-docs
- **Health**: http://localhost:8083/actuator/health

## 🔧 Configuration

Edit `src/main/resources/application.yml`:

- Port: 8083
- Database: bookingdb
- Eureka: http://localhost:8761/eureka/

## 📦 Import Postman Collection

Import `Booking-Service-API.postman_collection.json` for ready-to-use API tests.

## ⚠️ Troubleshooting

**Database connection failed?**

- Check MySQL is running
- Verify credentials in application.yml

**Eureka registration failed?**

- Start Eureka Server first
- Check port 8761 is accessible

**Feign client errors?**

- Ensure train-service, route-service, payment-service are running
- Check all services registered with Eureka

## 📖 More Information

- Full documentation: `README.md`
- Setup guide: `SETUP_VERIFICATION.md`
- Implementation details: `IMPLEMENTATION_SUMMARY.md`

## 🎉 You're Ready!

The Booking Service is now running and ready to handle train ticket bookings!
