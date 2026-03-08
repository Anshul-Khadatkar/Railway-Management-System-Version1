package com.railway.booking_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "train-service")
public interface TrainServiceClient {

    @GetMapping("/api/trains/{trainId}")
    Object getTrainById(@PathVariable("trainId") Long trainId);
}
