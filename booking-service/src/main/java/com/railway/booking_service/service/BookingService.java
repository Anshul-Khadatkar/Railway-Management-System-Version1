package com.railway.booking_service.service;

import com.railway.booking_service.dto.request.BookingRequestDTO;
import com.railway.booking_service.dto.response.BookingResponseDTO;

import java.util.List;

public interface BookingService {

    BookingResponseDTO createBooking(BookingRequestDTO bookingRequest);

    BookingResponseDTO getBookingByPnr(String pnr);

    List<BookingResponseDTO> getBookingsByUserId(Long userId);

    void cancelBooking(String pnr);
}
