package com.railway.station_service.config;

import com.railway.station_service.entity.Station;
import com.railway.station_service.repository.StationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final StationRepository stationRepository;

    @Override
    public void run(String... args) throws Exception {
        if (stationRepository.count() == 0) {
            log.info("Initializing sample station data...");

            Station csmt = Station.builder()
                    .stationCode("CSMT")
                    .stationName("Chhatrapati Shivaji Maharaj Terminus")
                    .city("Mumbai")
                    .state("Maharashtra")
                    .build();

            Station pune = Station.builder()
                    .stationCode("PUNE")
                    .stationName("Pune Junction")
                    .city("Pune")
                    .state("Maharashtra")
                    .build();

            Station ndls = Station.builder()
                    .stationCode("NDLS")
                    .stationName("New Delhi Railway Station")
                    .city("New Delhi")
                    .state("Delhi")
                    .build();

            Station bct = Station.builder()
                    .stationCode("BCT")
                    .stationName("Mumbai Central")
                    .city("Mumbai")
                    .state("Maharashtra")
                    .build();

            Station surat = Station.builder()
                    .stationCode("SURAT")
                    .stationName("Surat Railway Station")
                    .city("Surat")
                    .state("Gujarat")
                    .build();

            stationRepository.save(csmt);
            stationRepository.save(pune);
            stationRepository.save(ndls);
            stationRepository.save(bct);
            stationRepository.save(surat);

            log.info("Sample station data initialized successfully!");
        } else {
            log.info("Station data already exists, skipping initialization.");
        }
    }
}