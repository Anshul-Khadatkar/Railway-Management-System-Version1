package com.railway.route_service.service;

import com.railway.route_service.dto.request.AddStationToRouteRequest;
import com.railway.route_service.dto.request.CreateRouteRequest;
import com.railway.route_service.dto.response.RouteResponse;
import com.railway.route_service.dto.response.RouteStationResponse;
import com.railway.route_service.entity.Route;
import com.railway.route_service.entity.RouteStation;
import com.railway.route_service.exception.ResourceNotFoundException;
import com.railway.route_service.repository.RouteRepository;
import com.railway.route_service.repository.RouteStationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RouteServiceImpl implements RouteService {
    
    private static final Logger log = LoggerFactory.getLogger(RouteServiceImpl.class);
    
    @Autowired
    private RouteRepository routeRepository;
    
    @Autowired
    private RouteStationRepository routeStationRepository;
    
    @Override
    public RouteResponse createRoute(CreateRouteRequest request) {
        log.info("Creating new route: {}", request.getRouteName());
        
        Route route = new Route();
        route.setRouteName(request.getRouteName());
        route.setSourceStationId(request.getSourceStationId());
        route.setDestinationStationId(request.getDestinationStationId());
        route.setTotalDistance(request.getTotalDistance());
        
        Route savedRoute = routeRepository.save(route);
        log.info("Route created successfully with ID: {}", savedRoute.getRouteId());
        
        return convertToRouteResponse(savedRoute);
    }
    
    @Override
    public RouteStationResponse addStationToRoute(Long routeId, AddStationToRouteRequest request) {
        log.info("Adding station {} to route {}", request.getStationId(), routeId);
        
        // Verify route exists
        Route route = routeRepository.findById(routeId)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found with ID: " + routeId));
        
        RouteStation routeStation = new RouteStation();
        routeStation.setRouteId(routeId);
        routeStation.setStationId(request.getStationId());
        routeStation.setStopOrder(request.getStopOrder());
        routeStation.setDistanceFromSource(request.getDistanceFromSource());
        
        RouteStation savedRouteStation = routeStationRepository.save(routeStation);
        log.info("Station added successfully to route with stop order: {}", savedRouteStation.getStopOrder());
        
        return convertToRouteStationResponse(savedRouteStation);
    }
    
    @Override
    @Transactional(readOnly = true)
    public RouteResponse getRoute(Long routeId) {
        log.info("Fetching route with ID: {}", routeId);
        
        Route route = routeRepository.findById(routeId)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found with ID: " + routeId));
        
        List<RouteStation> stations = routeStationRepository.findByRouteIdOrderByStopOrder(routeId);
        
        RouteResponse response = convertToRouteResponse(route);
        response.setStations(stations.stream()
                .map(this::convertToRouteStationResponse)
                .collect(Collectors.toList()));
        
        log.info("Route fetched successfully: {}", route.getRouteName());
        return response;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<RouteStationResponse> getStationsByRoute(Long routeId) {
        log.info("Fetching stations for route ID: {}", routeId);
        
        // Verify route exists
        routeRepository.findById(routeId)
                .orElseThrow(() -> new ResourceNotFoundException("Route not found with ID: " + routeId));
        
        List<RouteStation> stations = routeStationRepository.findByRouteIdOrderByStopOrder(routeId);
        
        log.info("Found {} stations for route ID: {}", stations.size(), routeId);
        return stations.stream()
                .map(this::convertToRouteStationResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public Boolean verifyRoute(Long trainId, String sourceStation, String destinationStation) {
        log.info("Verifying route for train ID: {}, from {} to {}", trainId, sourceStation, destinationStation);
        
        // For now, we'll implement a simple verification that always returns true
        // In a real implementation, you would:
        // 1. Find routes associated with the train
        // 2. Check if the source and destination stations exist in the route
        // 3. Verify the order of stations
        
        // Simple validation - just check that source and destination are different
        if (sourceStation == null || destinationStation == null || sourceStation.equals(destinationStation)) {
            log.warn("Invalid route verification: source={}, destination={}", sourceStation, destinationStation);
            return false;
        }
        
        log.info("Route verification successful for train ID: {}", trainId);
        return true;
    }
    
    private RouteResponse convertToRouteResponse(Route route) {
        RouteResponse response = new RouteResponse();
        response.setRouteId(route.getRouteId());
        response.setRouteName(route.getRouteName());
        response.setSourceStationId(route.getSourceStationId());
        response.setDestinationStationId(route.getDestinationStationId());
        response.setTotalDistance(route.getTotalDistance());
        return response;
    }
    
    private RouteStationResponse convertToRouteStationResponse(RouteStation routeStation) {
        RouteStationResponse response = new RouteStationResponse();
        response.setStationId(routeStation.getStationId());
        response.setStopOrder(routeStation.getStopOrder());
        response.setDistanceFromSource(routeStation.getDistanceFromSource());
        return response;
    }
}