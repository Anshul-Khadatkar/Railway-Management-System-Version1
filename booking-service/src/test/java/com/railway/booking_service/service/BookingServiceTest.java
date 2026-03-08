package com.railway.booking_service.service;

import com.railway.booking_service.config.TestConfig;
import com.railway.booking_service.dto.request.BookingRequestDTO;
import com.railway.booking_service.dto.request.PassengerRequestDTO;
import com.railway.booking_service.dto.response.BookingResponseDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestConfig.class)
public class BookingServiceTest {

    @Autowired
    private BookingService bookingService;

    @Test
    public void testCreateBookingSuccess() {
        BookingRequestDTO request = createSampleBookingRequest();
        BookingResponseDTO response = bookingService.createBooking(request);

        assertNotNull(response);
        assertNotNull(response.getPnr());
        assertEquals("CONFIRMED", response.getStatus());
        assertEquals(request.getTrainId(), response.getTrainId());
        assertEquals(1000.0, response.getTotalFare());
    }

    private BookingRequestDTO createSampleBookingRequest() {
        BookingRequestDTO request = new BookingRequestDTO();
        request.setUserId(1L);
        request.setTrainId(1L);
        request.setSourceStation("Delhi");
        request.setDestinationStation("Mumbai");
        request.setJourneyDate(LocalDate.now().plusDays(1));

        PassengerRequestDTO passenger1 = new PassengerRequestDTO();
        passenger1.setName("John Doe");
        passenger1.setAge(30);
        passenger1.setGender("MALE");

        PassengerRequestDTO passenger2 = new PassengerRequestDTO();
        passenger2.setName("Jane Doe");
        passenger2.setAge(28);
        passenger2.setGender("FEMALE");

        request.setPassengers(List.of(passenger1, passenger2));
        return request;
    }
}