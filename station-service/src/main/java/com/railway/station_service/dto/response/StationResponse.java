package com.railway.station_service.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
public class StationResponse {

    private Long id;
    private String stationCode;
    private String stationName;
    private String city;
    private String state;
}