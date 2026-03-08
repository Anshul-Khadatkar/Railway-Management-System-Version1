package com.railway.route_service.controller;

import com.railway.route_service.dto.request.AddStationToRouteRequest;
import com.railway.route_service.dto.request.CreateRouteRequest;
import com.railway.route_service.dto.response.RouteResponse;
import com.railway.route_service.dto.response.RouteStationResponse;
import com.railway.route_service.service.RouteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
@Tag(name = "Route Management", description = "APIs for managing railway routes and stations")
public class RouteController {
    
    private static final Logger log = LoggerFactory.getLogger(RouteController.class);
    
    @Autowired
    private RouteService routeService;
    
    @PostMapping
    @Operation(summary = "Create a new route", description = "Creates a new railway route with source and destination stations")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Route created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input parameters"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<RouteResponse> createRoute(
            @Valid @RequestBody CreateRouteRequest request) {
        log.info("Received request to create route: {}", request.getRouteName());
        
        RouteResponse response = routeService.createRoute(request);
        
        log.info("Route created successfully with ID: {}", response.getRouteId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @PostMapping("/{routeId}/stations")
    @Operation(summary = "Add station to route", description = "Adds a station to an existing route with stop order and distance")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Station added to route successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input parameters"),
            @ApiResponse(responseCode = "404", description = "Route not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<RouteStationResponse> addStationToRoute(
            @Parameter(description = "Route ID", required = true) @PathVariable Long routeId,
            @Valid @RequestBody AddStationToRouteRequest request) {
        log.info("Received request to add station {} to route {}", request.getStationId(), routeId);
        
        RouteStationResponse response = routeService.addStationToRoute(routeId, request);
        
        log.info("Station added successfully to route {}", routeId);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{routeId}")
    @Operation(summary = "Get route by ID", description = "Retrieves a route with all its stations by route ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Route retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Route not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<RouteResponse> getRoute(
            @Parameter(description = "Route ID", required = true) @PathVariable Long routeId) {
        log.info("Received request to get route with ID: {}", routeId);
        
        RouteResponse response = routeService.getRoute(routeId);
        
        log.info("Route retrieved successfully: {}", response.getRouteName());
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{routeId}/stations")
    @Operation(summary = "Get stations by route", description = "Retrieves all stations for a specific route ordered by stop order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stations retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Route not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<List<RouteStationResponse>> getStationsByRoute(
            @Parameter(description = "Route ID", required = true) @PathVariable Long routeId) {
        log.info("Received request to get stations for route ID: {}", routeId);
        
        List<RouteStationResponse> response = routeService.getStationsByRoute(routeId);
        
        log.info("Retrieved {} stations for route ID: {}", response.size(), routeId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/verify/{trainId}/{sourceStation}/{destinationStation}")
    @Operation(summary = "Verify route", description = "Verifies if a route exists for the given train between source and destination stations")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Route verification completed"),
            @ApiResponse(responseCode = "400", description = "Invalid input parameters"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Boolean> verifyRoute(
            @Parameter(description = "Train ID", required = true) @PathVariable Long trainId,
            @Parameter(description = "Source station name", required = true) @PathVariable String sourceStation,
            @Parameter(description = "Destination station name", required = true) @PathVariable String destinationStation) {
        log.info("Received request to verify route for train {}: {} to {}", trainId, sourceStation, destinationStation);
        
        Boolean isValidRoute = routeService.verifyRoute(trainId, sourceStation, destinationStation);
        
        log.info("Route verification result for train {}: {}", trainId, isValidRoute);
        return ResponseEntity.ok(isValidRoute);
    }
}