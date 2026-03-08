package com.railway.route_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RouteStationResponse {

    private Long stationId;
    private Integer stopOrder;
    private Double distanceFromSource;
}