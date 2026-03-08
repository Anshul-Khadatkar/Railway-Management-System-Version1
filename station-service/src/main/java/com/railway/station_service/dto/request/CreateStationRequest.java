package com.railway.station_service.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateStationRequest {

    private String stationCode;
    private String stationName;
    private String city;
    private String state;
}