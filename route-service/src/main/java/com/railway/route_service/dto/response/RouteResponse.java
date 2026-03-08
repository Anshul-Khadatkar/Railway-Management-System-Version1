package com.railway.route_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RouteResponse {

    private Long routeId;
    private String routeName;
    private Long sourceStationId;
    private Long destinationStationId;
    private Double totalDistance;
    private List<RouteStationResponse> stations;
}