package com.railway.station_service.controller;

import com.railway.station_service.dto.request.CreateStationRequest;
import com.railway.station_service.dto.response.StationResponse;
import com.railway.station_service.service.StationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stations")
@RequiredArgsConstructor
@Slf4j
public class StationController {

    private final StationService stationService;

    @GetMapping
    public ResponseEntity<List<StationResponse>> getAllStations() {
        log.info("GET /api/stations - Fetching all stations");
        List<StationResponse> stations = stationService.getAllStations();
        return ResponseEntity.ok(stations);
    }

    @GetMapping("/{stationCode}")
    public ResponseEntity<StationResponse> getStationByCode(@PathVariable String stationCode) {
        log.info("GET /api/stations/{} - Fetching station by code", stationCode);
        StationResponse station = stationService.getStationByCode(stationCode);
        return ResponseEntity.ok(station);
    }

    @PostMapping
    public ResponseEntity<StationResponse> createStation(@RequestBody CreateStationRequest request) {
        log.info("POST /api/stations - Creating new station with code: {}", request.getStationCode());
        StationResponse createdStation = stationService.createStation(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStation);
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<StationResponse>> getStationsByCity(@PathVariable String city) {
        log.info("GET /api/stations/city/{} - Fetching stations by city", city);
        List<StationResponse> stations = stationService.getStationsByCity(city);
        return ResponseEntity.ok(stations);
    }
}