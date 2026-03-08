package com.railway.passenger_service.service;

import com.railway.passenger_service.dto.PassengerRequestDTO;
import com.railway.passenger_service.dto.PassengerResponseDTO;
import com.railway.passenger_service.exception.PassengerException;
import com.railway.passenger_service.model.PassengerDocument;
import com.railway.passenger_service.repository.PassengerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PassengerServiceImpl implements PassengerService {

    private final PassengerRepository passengerRepository;

    @Override
    @Transactional
    public PassengerResponseDTO savePassengers(PassengerRequestDTO request) {
        log.info("Saving passengers for PNR {}", request.getPnr());

        // Check if passengers already exist for this PNR
        if (passengerRepository.findByPnr(request.getPnr()).isPresent()) {
            log.error("Passengers already exist for PNR {}", request.getPnr());
            throw new PassengerException("Passengers already exist for PNR: " + request.getPnr());
        }

        // Validate passenger count
        if (request.getPassengers().size() > 6) {
            log.error("Maximum 6 passengers allowed, but {} provided for PNR {}",
                    request.getPassengers().size(), request.getPnr());
            throw new PassengerException("Maximum 6 passengers allowed");
        }

        // Create and save passenger document
        PassengerDocument document = new PassengerDocument();
        document.setPnr(request.getPnr());
        document.setPassengers(request.getPassengers());

        PassengerDocument savedDocument = passengerRepository.save(document);
        log.info("Successfully saved {} passengers for PNR {}",
                savedDocument.getPassengers().size(), savedDocument.getPnr());

        return new PassengerResponseDTO(savedDocument.getPnr(), savedDocument.getPassengers());
    }

    @Override
    public PassengerResponseDTO getPassengersByPnr(String pnr) {
        log.info("Retrieving passengers for PNR {}", pnr);

        PassengerDocument document = passengerRepository.findByPnr(pnr)
                .orElseThrow(() -> {
                    log.error("No passengers found for PNR {}", pnr);
                    return new PassengerException("No passengers found for PNR: " + pnr);
                });

        log.info("Found {} passengers for PNR {}", document.getPassengers().size(), pnr);
        return new PassengerResponseDTO(document.getPnr(), document.getPassengers());
    }

    @Override
    @Transactional
    public void deletePassengersByPnr(String pnr) {
        log.info("Deleting passengers for PNR {}", pnr);

        if (!passengerRepository.findByPnr(pnr).isPresent()) {
            log.error("No passengers found for PNR {} to delete", pnr);
            throw new PassengerException("No passengers found for PNR: " + pnr);
        }

        passengerRepository.deleteByPnr(pnr);
        log.info("Successfully deleted passengers for PNR {}", pnr);
    }
}