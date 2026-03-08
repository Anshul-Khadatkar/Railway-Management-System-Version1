package com.railway.passenger_service.dto;

import com.railway.passenger_service.model.Passenger;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassengerRequestDTO {

    @NotBlank(message = "PNR cannot be blank")
    private String pnr;

    @NotEmpty(message = "Passenger list cannot be empty")
    @Size(max = 6, message = "Maximum 6 passengers allowed")
    @Valid
    private List<Passenger> passengers;
}