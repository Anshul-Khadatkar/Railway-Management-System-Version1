package com.railway.booking_service.service;

import com.railway.booking_service.client.*;
import com.railway.booking_service.dto.request.BookingRequestDTO;
import com.railway.booking_service.dto.response.BookingResponseDTO;
import com.railway.booking_service.dto.response.PassengerResponseDTO;
import com.railway.booking_service.entity.Booking;
import com.railway.booking_service.entity.BookingStatus;
import com.railway.booking_service.exception.*;
import com.railway.booking_service.repository.BookingRepository;
import com.railway.booking_service.util.PNRGenerator;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final PNRGenerator pnrGenerator;
    private final TrainServiceClient trainServiceClient;
    private final RouteServiceClient routeServiceClient;
    private final PassengerServiceClient passengerServiceClient;
    private final PaymentServiceClient paymentServiceClient;

    @Override
    @Transactional
    public BookingResponseDTO createBooking(BookingRequestDTO bookingRequest) {
        log.info("Creating booking for user: {}, train: {}", bookingRequest.getUserId(), bookingRequest.getTrainId());

        if (bookingRequest.getPassengers() == null || bookingRequest.getPassengers().isEmpty()) {
            throw new InvalidPassengerCountException("At least one passenger is required");
        }
        if (bookingRequest.getPassengers().size() > 6) {
            throw new InvalidPassengerCountException("Maximum 6 passengers allowed per booking");
        }
        log.info("Passenger count validated: {}", bookingRequest.getPassengers().size());

        try {
            trainServiceClient.getTrainById(bookingRequest.getTrainId());
            log.info("Train verified: {}", bookingRequest.getTrainId());
        } catch (FeignException.NotFound e) {
            log.error("Train not found: {}", bookingRequest.getTrainId());
            throw new TrainNotFoundException("Train with ID " + bookingRequest.getTrainId() + " not found");
        } catch (Exception e) {
            log.error("Error verifying train: {}", e.getMessage());
            throw new RuntimeException("Unable to verify train: " + e.getMessage());
        }

        try {
            Boolean routeExists = routeServiceClient.verifyRoute(bookingRequest.getTrainId(), bookingRequest.getSourceStation(), bookingRequest.getDestinationStation());
            if (!routeExists) {
                throw new RouteNotFoundException("Route not found for train " + bookingRequest.getTrainId() + " from " + bookingRequest.getSourceStation() + " to " + bookingRequest.getDestinationStation());
            }
            log.info("Route verified for train: {}", bookingRequest.getTrainId());
        } catch (FeignException.NotFound e) {
            log.error("Route not found");
            throw new RouteNotFoundException("Route not found for the specified train and stations");
        } catch (RouteNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error verifying route: {}", e.getMessage());
            throw new RuntimeException("Unable to verify route: " + e.getMessage());
        }

        String pnr = pnrGenerator.generateUniquePNR();
        log.info("Generated PNR: {}", pnr);

        Double totalFare = calculateFare(bookingRequest.getPassengers().size());

        Booking booking = new Booking();
        booking.setPnr(pnr);
        booking.setUserId(bookingRequest.getUserId());
        booking.setTrainId(bookingRequest.getTrainId());
        booking.setSourceStation(bookingRequest.getSourceStation());
        booking.setDestinationStation(bookingRequest.getDestinationStation());
        booking.setJourneyDate(bookingRequest.getJourneyDate());
        booking.setStatus(BookingStatus.PENDING);
        booking.setTotalFare(totalFare);
        booking.setPassengerCount(bookingRequest.getPassengers().size());

        booking = bookingRepository.save(booking);
        log.info("Booking saved with ID: {}, PNR: {}", booking.getId(), booking.getPnr());

        List<PassengerResponseDTO> passengers = new ArrayList<>();
        try {
            passengers = passengerServiceClient.createPassengers(booking.getId(), bookingRequest.getPassengers());
            log.info("Passengers created successfully for booking: {}", booking.getId());
        } catch (Exception e) {
            log.error("Failed to create passengers: {}", e.getMessage());
            booking.setStatus(BookingStatus.FAILED);
            bookingRepository.save(booking);
            throw new PassengerServiceUnavailableException("Failed to create passengers: " + e.getMessage());
        }

        try {
            Boolean paymentSuccess = paymentServiceClient.initiatePayment(booking.getId(), booking.getUserId(), booking.getTotalFare());

            if (paymentSuccess) {
                booking.setStatus(BookingStatus.CONFIRMED);
                log.info("Payment successful for booking: {}", booking.getId());
            } else {
                booking.setStatus(BookingStatus.FAILED);
                log.error("Payment failed for booking: {}", booking.getId());
                throw new PaymentFailedException("Payment failed for booking");
            }
        } catch (PaymentFailedException e) {
            booking.setStatus(BookingStatus.FAILED);
            bookingRepository.save(booking);
            throw e;
        } catch (Exception e) {
            log.error("Payment processing error: {}", e.getMessage());
            booking.setStatus(BookingStatus.FAILED);
            bookingRepository.save(booking);
            throw new PaymentFailedException("Payment processing failed: " + e.getMessage());
        }

        booking = bookingRepository.save(booking);
        log.info("Booking completed with status: {}", booking.getStatus());

        return mapToResponseDTO(booking, passengers);
    }

    @Override
    public BookingResponseDTO getBookingByPnr(String pnr) {
        log.info("Fetching booking by PNR: {}", pnr);
        Booking booking = bookingRepository.findByPnr(pnr).orElseThrow(() -> new BookingNotFoundException("Booking not found with PNR: " + pnr));

        List<PassengerResponseDTO> passengers = new ArrayList<>();
        try {
            passengers = passengerServiceClient.getPassengersByBookingId(booking.getId());
        } catch (Exception e) {
            log.error("Failed to fetch passengers for booking: {}", booking.getId());
        }

        return mapToResponseDTO(booking, passengers);
    }

    @Override
    public List<BookingResponseDTO> getBookingsByUserId(Long userId) {
        log.info("Fetching bookings for user: {}", userId);
        List<Booking> bookings = bookingRepository.findByUserId(userId);

        List<BookingResponseDTO> responses = new ArrayList<>();
        for (Booking booking : bookings) {
            List<PassengerResponseDTO> passengers = new ArrayList<>();
            try {
                passengers = passengerServiceClient.getPassengersByBookingId(booking.getId());
            } catch (Exception e) {
                log.error("Failed to fetch passengers for booking: {}", booking.getId());
            }
            responses.add(mapToResponseDTO(booking, passengers));
        }

        return responses;
    }

    @Override
    @Transactional
    public void cancelBooking(String pnr) {
        log.info("Cancelling booking with PNR: {}", pnr);
        Booking booking = bookingRepository.findByPnr(pnr).orElseThrow(() -> new BookingNotFoundException("Booking not found with PNR: " + pnr));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking is already cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
        log.info("Booking cancelled successfully: {}", pnr);
    }

    private Double calculateFare(int passengerCount) {
        return passengerCount * 500.0;
    }

    private BookingResponseDTO mapToResponseDTO(Booking booking, List<PassengerResponseDTO> passengers) {
        BookingResponseDTO response = new BookingResponseDTO();
        response.setPnr(booking.getPnr());
        response.setBookingId(booking.getId());
        response.setStatus(booking.getStatus().name());
        response.setTrainId(booking.getTrainId());
        response.setSourceStation(booking.getSourceStation());
        response.setDestinationStation(booking.getDestinationStation());
        response.setJourneyDate(booking.getJourneyDate());
        response.setTotalFare(booking.getTotalFare());
        response.setPassengerCount(booking.getPassengerCount());
        response.setPassengers(passengers);
        return response;
    }
}
