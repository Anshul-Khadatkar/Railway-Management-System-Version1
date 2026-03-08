package com.railway.booking_service.client;

import com.railway.booking_service.dto.request.PassengerRequestDTO;
import com.railway.booking_service.dto.response.PassengerResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "passenger-service")
public interface PassengerServiceClient {

    @PostMapping("/api/passengers/booking/{bookingId}")
    List<PassengerResponseDTO> createPassengers(
            @PathVariable("bookingId") Long bookingId,
            @RequestBody List<PassengerRequestDTO> passengers
    );

    @GetMapping("/api/passengers/booking/{bookingId}")
    List<PassengerResponseDTO> getPassengersByBookingId(@PathVariable("bookingId") Long bookingId);
}
