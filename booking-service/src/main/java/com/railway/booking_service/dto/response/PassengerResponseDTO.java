package com.railway.booking_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassengerResponseDTO {

    private String name;
    private Integer age;
    private String gender;
    private String seatNumber;
}
