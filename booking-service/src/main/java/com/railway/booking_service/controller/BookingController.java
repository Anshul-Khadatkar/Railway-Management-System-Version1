package com.railway.booking_service.controller;

import com.railway.booking_service.dto.request.BookingRequestDTO;
import com.railway.booking_service.dto.response.BookingResponseDTO;
import com.railway.booking_service.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "Booking Management", description = "APIs for managing train bookings")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @Operation(summary = "Create a new booking", description = "Creates a new train booking with passengers")
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO bookingRequest) {
        BookingResponseDTO response = bookingService.createBooking(bookingRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/pnr/{pnr}")
    @Operation(summary = "Get booking by PNR", description = "Retrieves booking details using PNR number")
    public ResponseEntity<BookingResponseDTO> getBookingByPnr(@PathVariable String pnr) {
        BookingResponseDTO response = bookingService.getBookingByPnr(pnr);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get bookings by user", description = "Retrieves all bookings for a specific user")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsByUserId(@PathVariable Long userId) {
        List<BookingResponseDTO> responses = bookingService.getBookingsByUserId(userId);
        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/{pnr}")
    @Operation(summary = "Cancel booking", description = "Cancels a booking using PNR number")
    public ResponseEntity<String> cancelBooking(@PathVariable String pnr) {
        bookingService.cancelBooking(pnr);
        return ResponseEntity.ok("Booking cancelled successfully");
    }
}
