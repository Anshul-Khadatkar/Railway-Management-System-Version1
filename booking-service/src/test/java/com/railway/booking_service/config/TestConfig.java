package com.railway.booking_service.config;

import com.railway.booking_service.client.PaymentServiceClient;
import com.railway.booking_service.client.PassengerServiceClient;
import com.railway.booking_service.client.RouteServiceClient;
import com.railway.booking_service.client.TrainServiceClient;
import com.railway.booking_service.dto.request.PassengerRequestDTO;
import com.railway.booking_service.dto.response.PassengerResponseDTO;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import java.util.List;
import java.util.stream.Collectors;

@TestConfiguration
public class TestConfig {

    @Bean
    @Primary
    public PaymentServiceClient mockPaymentServiceClient() {
        PaymentServiceClient mock = Mockito.mock(PaymentServiceClient.class);
        // Always return true for successful payment
        Mockito.when(mock.initiatePayment(Mockito.anyLong(), Mockito.anyLong(), Mockito.anyDouble()))
                .thenReturn(true);
        return mock;
    }

    @Bean
    @Primary
    public TrainServiceClient mockTrainServiceClient() {
        TrainServiceClient mock = Mockito.mock(TrainServiceClient.class);
        // Mock train exists for any ID
        Mockito.when(mock.getTrainById(Mockito.anyLong()))
                .thenReturn("Mock Train");
        return mock;
    }

    @Bean
    @Primary
    public RouteServiceClient mockRouteServiceClient() {
        RouteServiceClient mock = Mockito.mock(RouteServiceClient.class);
        // Always return true for route verification
        Mockito.when(mock.verifyRoute(Mockito.anyLong(), Mockito.anyString(), Mockito.anyString()))
                .thenReturn(true);
        return mock;
    }

    @Bean
    @Primary
    public PassengerServiceClient mockPassengerServiceClient() {
        PassengerServiceClient mock = Mockito.mock(PassengerServiceClient.class);
        
        // Mock passenger creation
        Mockito.when(mock.createPassengers(Mockito.anyLong(), Mockito.anyList()))
                .thenAnswer(invocation -> {
                    List<PassengerRequestDTO> requests = invocation.getArgument(1);
                    return requests.stream()
                            .map(req -> {
                                PassengerResponseDTO response = new PassengerResponseDTO();
                                response.setName(req.getName());
                                response.setAge(req.getAge());
                                response.setGender(req.getGender());
                                response.setSeatNumber("A" + (req.getAge() % 100)); // Mock seat number
                                return response;
                            })
                            .collect(Collectors.toList());
                });

        // Mock passenger retrieval
        Mockito.when(mock.getPassengersByBookingId(Mockito.anyLong()))
                .thenReturn(List.of());
        
        return mock;
    }
}