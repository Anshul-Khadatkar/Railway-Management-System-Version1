package com.railway.booking_service.util;

import com.railway.booking_service.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
@RequiredArgsConstructor
public class PNRGenerator {

    private final BookingRepository bookingRepository;
    private static final SecureRandom secureRandom = new SecureRandom();

    public String generateUniquePNR() {
        String pnr;
        do {
            pnr = generatePNR();
        } while (bookingRepository.findByPnr(pnr).isPresent());
        return pnr;
    }

    private String generatePNR() {
        StringBuilder pnr = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            pnr.append(secureRandom.nextInt(10));
        }
        return pnr.toString();
    }
}
