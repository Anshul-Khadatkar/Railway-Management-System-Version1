package com.railway.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // User Service Routes
                .route("user-service", r -> r.path("/api/users/**")
                        .uri("lb://USER-SERVICE"))

                // Station Service Routes
                .route("station-service", r -> r.path("/api/stations/**")
                        .uri("lb://STATION-SERVICE"))

                // Train Service Routes
                .route("train-service", r -> r.path("/api/trains/**")
                        .uri("lb://TRAIN-SERVICE"))

                // Route Service Routes
                .route("route-service", r -> r.path("/api/routes/**")
                        .uri("lb://ROUTE-SERVICE"))

                // Booking Service Routes
                .route("booking-service", r -> r.path("/api/bookings/**")
                        .uri("lb://BOOKING-SERVICE"))

                // Passenger Service Routes
                .route("passenger-service", r -> r.path("/api/passengers/**")
                        .uri("lb://PASSENGER-SERVICE"))

                // Payment Service Routes
                .route("payment-service", r -> r.path("/api/payments/**")
                        .uri("lb://PAYMENT-SERVICE"))

                .build();
    }
}