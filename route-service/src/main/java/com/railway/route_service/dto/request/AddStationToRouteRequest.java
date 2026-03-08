package com.railway.route_service.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddStationToRouteRequest {

    @NotNull(message = "Station ID is required")
    @Positive(message = "Station ID must be positive")
    private Long stationId;

    @NotNull(message = "Stop order is required")
    @Positive(message = "Stop order must be positive")
    private Integer stopOrder;

    @NotNull(message = "Distance from source is required")
    @PositiveOrZero(message = "Distance from source must be positive or zero")
    private Double distanceFromSource;
}