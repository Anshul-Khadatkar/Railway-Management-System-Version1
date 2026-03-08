package com.railway.booking_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "payment-service")
public interface PaymentServiceClient {

    @PostMapping("/api/payments/initiate")
    Boolean initiatePayment(
            @RequestParam("bookingId") Long bookingId,
            @RequestParam("userId") Long userId,
            @RequestParam("amount") Double amount
    );
}
