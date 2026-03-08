package com.railway.passenger_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "passengers")
public class PassengerDocument {

    @Id
    private String id;

    @NotBlank(message = "PNR cannot be blank")
    @Indexed(unique = true)
    private String pnr;

    @NotEmpty(message = "Passenger list cannot be empty")
    @Size(max = 6, message = "Maximum 6 passengers allowed")
    @Valid
    private List<Passenger> passengers;
}