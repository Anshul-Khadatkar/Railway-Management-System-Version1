package com.railway.booking_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDTO {

    private String pnr;
    private Long bookingId;
    private String status;
    private Long trainId;
    private String sourceStation;
    private String destinationStation;
    private LocalDate journeyDate;
    private Double totalFare;
    private Integer passengerCount;
    private List<PassengerResponseDTO> passengers;
}
