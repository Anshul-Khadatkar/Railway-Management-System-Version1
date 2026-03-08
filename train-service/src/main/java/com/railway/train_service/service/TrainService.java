package com.railway.train_service.service;

import com.railway.train_service.dto.request.TrainRequestDTO;
import com.railway.train_service.dto.response.TrainResponseDTO;

import java.util.List;

public interface TrainService {

    TrainResponseDTO createTrain(TrainRequestDTO request);

    List<TrainResponseDTO> getAllTrains();

    TrainResponseDTO getTrainById(Long id);

    List<TrainResponseDTO> searchTrains(String source, String destination);
}