package com.railway.passenger_service.controller;

import com.railway.passenger_service.dto.PassengerRequestDTO;
import com.railway.passenger_service.dto.PassengerResponseDTO;
import com.railway.passenger_service.service.PassengerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/passengers")
@RequiredArgsConstructor
@Tag(name = "Passenger Management", description = "APIs for managing passenger details")
public class PassengerController {

    private final PassengerService passengerService;

    @PostMapping
    @Operation(summary = "Save passenger details", description = "Save passenger details for a booking (PNR)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Passengers saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "409", description = "Passengers already exist for PNR")
    })
    public ResponseEntity<PassengerResponseDTO> savePassengers(
            @Valid @RequestBody PassengerRequestDTO request) {
        PassengerResponseDTO response = passengerService.savePassengers(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{pnr}")
    @Operation(summary = "Get passengers by PNR", description = "Retrieve all passengers for a given PNR")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Passengers retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No passengers found for PNR")
    })
    public ResponseEntity<PassengerResponseDTO> getPassengersByPnr(
            @Parameter(description = "PNR number", required = true) @PathVariable String pnr) {
        PassengerResponseDTO response = passengerService.getPassengersByPnr(pnr);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{pnr}")
    @Operation(summary = "Delete passengers by PNR", description = "Delete all passengers for a given PNR")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Passengers deleted successfully"),
            @ApiResponse(responseCode = "404", description = "No passengers found for PNR")
    })
    public ResponseEntity<Void> deletePassengersByPnr(
            @Parameter(description = "PNR number", required = true) @PathVariable String pnr) {
        passengerService.deletePassengersByPnr(pnr);
        return ResponseEntity.noContent().build();
    }
}