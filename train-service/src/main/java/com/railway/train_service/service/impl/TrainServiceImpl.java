package com.railway.train_service.service.impl;

import com.railway.train_service.dto.request.TrainRequestDTO;
import com.railway.train_service.dto.response.TrainResponseDTO;
import com.railway.train_service.entity.Train;
import com.railway.train_service.entity.TrainClass;
import com.railway.train_service.exception.TrainNotFoundException;
import com.railway.train_service.exception.DuplicateTrainNumberException;
import com.railway.train_service.repository.TrainRepository;
import com.railway.train_service.service.TrainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TrainServiceImpl implements TrainService {

    private final TrainRepository trainRepository;

    @Override
    public TrainResponseDTO createTrain(TrainRequestDTO request) {
        log.info("Creating train with number: {}", request.getTrainNumber());

        if (trainRepository.existsByTrainNumber(request.getTrainNumber())) {
            throw new DuplicateTrainNumberException(
                    "Train with number " + request.getTrainNumber() + " already exists");
        }

        Train train = new Train();
        train.setTrainNumber(request.getTrainNumber());
        train.setTrainName(request.getTrainName());
        train.setSourceStation(request.getSourceStation());
        train.setDestinationStation(request.getDestinationStation());

        List<TrainClass> trainClasses = request.getClasses().stream()
                .map(classDto -> {
                    TrainClass trainClass = new TrainClass();
                    trainClass.setClassType(classDto.getClassType());
                    trainClass.setTotalSeats(classDto.getTotalSeats());
                    trainClass.setFare(classDto.getFare());
                    trainClass.setTrain(train);
                    return trainClass;
                })
                .collect(Collectors.toList());

        train.setClasses(trainClasses);

        Train savedTrain = trainRepository.save(train);
        log.info("Train created successfully with ID: {}", savedTrain.getId());

        return convertToResponseDTO(savedTrain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrainResponseDTO> getAllTrains() {
        log.info("Fetching all trains");
        List<Train> trains = trainRepository.findAll();
        return trains.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TrainResponseDTO getTrainById(Long id) {
        log.info("Fetching train with ID: {}", id);
        Train train = trainRepository.findById(id)
                .orElseThrow(() -> new TrainNotFoundException("Train not found with ID: " + id));
        return convertToResponseDTO(train);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrainResponseDTO> searchTrains(String source, String destination) {
        log.info("Searching trains from {} to {}", source, destination);
        List<Train> trains = trainRepository.findBySourceStationAndDestinationStation(source, destination);
        return trains.stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    private TrainResponseDTO convertToResponseDTO(Train train) {
        TrainResponseDTO responseDTO = new TrainResponseDTO();
        responseDTO.setId(train.getId());
        responseDTO.setTrainNumber(train.getTrainNumber());
        responseDTO.setTrainName(train.getTrainName());
        responseDTO.setSourceStation(train.getSourceStation());
        responseDTO.setDestinationStation(train.getDestinationStation());

        List<TrainResponseDTO.TrainClassDTO> classDTOs = train.getClasses().stream()
                .map(trainClass -> {
                    TrainResponseDTO.TrainClassDTO classDTO = new TrainResponseDTO.TrainClassDTO();
                    classDTO.setClassType(trainClass.getClassType());
                    classDTO.setTotalSeats(trainClass.getTotalSeats());
                    classDTO.setFare(trainClass.getFare());
                    return classDTO;
                })
                .collect(Collectors.toList());

        responseDTO.setClasses(classDTOs);
        return responseDTO;
    }
}