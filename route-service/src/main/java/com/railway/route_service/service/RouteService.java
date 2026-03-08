package com.railway.route_service.service;

import com.railway.route_service.dto.request.AddStationToRouteRequest;
import com.railway.route_service.dto.request.CreateRouteRequest;
import com.railway.route_service.dto.response.RouteResponse;
import com.railway.route_service.dto.response.RouteStationResponse;

import java.util.List;

public interface RouteService {
    
    RouteResponse createRoute(CreateRouteRequest request);
    
    RouteStationResponse addStationToRoute(Long routeId, AddStationToRouteRequest request);
    
    RouteResponse getRoute(Long routeId);
    
    List<RouteStationResponse> getStationsByRoute(Long routeId);
    
    Boolean verifyRoute(Long trainId, String sourceStation, String destinationStation);
}