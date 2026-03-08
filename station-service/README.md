# Station Service

A microservice for managing railway stations in the Railway Management System.

## Features

- CRUD operations for railway stations
- Search stations by city
- Eureka service discovery integration
- MySQL database integration
- Clean architecture with DTOs

## API Endpoints

### Get All Stations

```
GET /api/stations
```

### Get Station by Code

```
GET /api/stations/{stationCode}
```

### Create New Station

```
POST /api/stations
Content-Type: application/json

{
  "stationCode": "CSMT",
  "stationName": "Chhatrapati Shivaji Maharaj Terminus",
  "city": "Mumbai",
  "state": "Maharashtra"
}
```

### Get Stations by City

```
GET /api/stations/city/{city}
```

## Configuration

- **Port**: 8083
- **Database**: MySQL (railway_station_db)
- **Eureka Server**: http://localhost:8761/eureka

## Sample Data

The service automatically initializes with sample stations:

- CSMT - Mumbai
- PUNE - Pune
- NDLS - New Delhi
- BCT - Mumbai Central
- SURAT - Surat

## Running the Service

1. Ensure MySQL is running on localhost:3306
2. Create database: `railway_station_db`
3. Start Eureka Server on port 8761
4. Run the application: `mvn spring-boot:run`
