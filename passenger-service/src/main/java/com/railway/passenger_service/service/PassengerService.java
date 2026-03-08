package com.railway.passenger_service.service;

import com.railway.passenger_service.dto.PassengerRequestDTO;
import com.railway.passenger_service.dto.PassengerResponseDTO;

public interface PassengerService {

    PassengerResponseDTO savePassengers(PassengerRequestDTO request);

    PassengerResponseDTO getPassengersByPnr(String pnr);

    void deletePassengersByPnr(String pnr);
}