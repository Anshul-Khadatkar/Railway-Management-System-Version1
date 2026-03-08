package com.railway.route_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRouteRequest {

    @NotBlank(message = "Route name is required")
    private String routeName;

    @NotNull(message = "Source station ID is required")
    @Positive(message = "Source station ID must be positive")
    private Long sourceStationId;

    @NotNull(message = "Destination station ID is required")
    @Positive(message = "Destination station ID must be positive")
    private Long destinationStationId;

    @NotNull(message = "Total distance is required")
    @Positive(message = "Total distance must be positive")
    private Double totalDistance;
}