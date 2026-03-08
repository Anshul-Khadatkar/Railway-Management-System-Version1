package com.railway.train_service.controller;

import com.railway.train_service.dto.request.TrainRequestDTO;
import com.railway.train_service.dto.response.TrainResponseDTO;
import com.railway.train_service.service.TrainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trains")
@RequiredArgsConstructor
@Slf4j
public class TrainController {

    private final TrainService trainService;

    @PostMapping
    public ResponseEntity<TrainResponseDTO> createTrain(@RequestBody TrainRequestDTO request) {
        log.info("Received request to create train: {}", request.getTrainNumber());
        TrainResponseDTO response = trainService.createTrain(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TrainResponseDTO>> getAllTrains() {
        log.info("Received request to get all trains");
        List<TrainResponseDTO> trains = trainService.getAllTrains();
        return ResponseEntity.ok(trains);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainResponseDTO> getTrainById(@PathVariable Long id) {
        log.info("Received request to get train by ID: {}", id);
        TrainResponseDTO train = trainService.getTrainById(id);
        return ResponseEntity.ok(train);
    }

    @GetMapping("/search")
    public ResponseEntity<List<TrainResponseDTO>> searchTrains(
            @RequestParam String source,
            @RequestParam String destination) {
        log.info("Received request to search trains from {} to {}", source, destination);
        List<TrainResponseDTO> trains = trainService.searchTrains(source, destination);
        return ResponseEntity.ok(trains);
    }
}