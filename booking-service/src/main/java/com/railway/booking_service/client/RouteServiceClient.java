package com.railway.booking_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "route-service")
public interface RouteServiceClient {

    @GetMapping("/api/routes/verify/{trainId}/{sourceStation}/{destinationStation}")
    Boolean verifyRoute(
            @PathVariable("trainId") Long trainId,
            @PathVariable("sourceStation") String sourceStation,
            @PathVariable("destinationStation") String destinationStation
    );
}
