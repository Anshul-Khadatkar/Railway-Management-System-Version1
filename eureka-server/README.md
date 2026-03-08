# Eureka Server - Service Registry

## Overview

This is the Service Registry (Eureka Server) for the Railway Reservation System. All microservices register themselves here for service discovery.

## Configuration

### Application Properties

- **Port**: 8761
- **Application Name**: service-registry
- **Self Registration**: Disabled (server doesn't register with itself)

## Running the Server

```bash
cd eureka-server
./mvnw spring-boot:run
```

## Accessing the Dashboard

Once started, access the Eureka Dashboard at:

```
http://localhost:8761
```

## Registering Microservices

To register a microservice with this Eureka Server, add the following to the service's `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
</dependency>
```

And configure in `application.yml`:

```yaml
spring:
  application:
    name: your-service-name

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true
```

## Registered Services

The following services should register with this server:

- User Service
- Train Service
- Station Service
- Booking Service
- Passenger Service
- Payment Service
- API Gateway

## Service Discovery

Services can communicate with each other using service names instead of hardcoded URLs:

```java
@FeignClient(name = "user-service")
public interface UserServiceClient {
    // API methods
}
```
