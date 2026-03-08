package com.railway.train_service.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrainRequestDTO {

    private String trainNumber;
    private String trainName;
    private String sourceStation;
    private String destinationStation;
    private List<TrainClassDTO> classes;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TrainClassDTO {
        private String classType;
        private int totalSeats;
        private double fare;
    }
}