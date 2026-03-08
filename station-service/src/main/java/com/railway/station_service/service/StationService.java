package com.railway.station_service.service;

import com.railway.station_service.dto.request.CreateStationRequest;
import com.railway.station_service.dto.response.StationResponse;
import com.railway.station_service.entity.Station;
import com.railway.station_service.exception.StationNotFoundException;
import com.railway.station_service.repository.StationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class StationService {

    private final StationRepository stationRepository;

    public List<StationResponse> getAllStations() {
        log.info("Fetching all stations");
        List<Station> stations = stationRepository.findAll();
        log.info("Found {} stations", stations.size());

        return stations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public StationResponse getStationByCode(String stationCode) {
        log.info("Fetching station with code: {}", stationCode);
        Station station = stationRepository.findByStationCode(stationCode)
                .orElseThrow(() -> new StationNotFoundException("Station not found with code: " + stationCode));

        log.info("Found station: {}", station.getStationName());
        return convertToResponse(station);
    }

    public StationResponse createStation(CreateStationRequest request) {
        log.info("Creating new station with code: {}", request.getStationCode());

        Station station = Station.builder()
                .stationCode(request.getStationCode())
                .stationName(request.getStationName())
                .city(request.getCity())
                .state(request.getState())
                .build();

        Station savedStation = stationRepository.save(station);
        log.info("Successfully created station with ID: {}", savedStation.getId());

        return convertToResponse(savedStation);
    }

    public List<StationResponse> getStationsByCity(String city) {
        log.info("Fetching stations in city: {}", city);
        List<Station> stations = stationRepository.findByCity(city);
        log.info("Found {} stations in city: {}", stations.size(), city);

        return stations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private StationResponse convertToResponse(Station station) {
        return StationResponse.builder()
                .id(station.getId())
                .stationCode(station.getStationCode())
                .stationName(station.getStationName())
                .city(station.getCity())
                .state(station.getState())
                .build();
    }
}