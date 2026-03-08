package com.railway.passenger_service.dto;

import com.railway.passenger_service.model.Passenger;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassengerResponseDTO {

    private String pnr;
    private List<Passenger> passengers;
}