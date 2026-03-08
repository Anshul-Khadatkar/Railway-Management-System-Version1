package com.railway.train_service.config;

import com.railway.train_service.entity.Train;
import com.railway.train_service.entity.TrainClass;
import com.railway.train_service.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final TrainRepository trainRepository;

    @Override
    public void run(String... args) throws Exception {
        if (trainRepository.count() == 0) {
            log.info("Initializing sample train data...");

            // Create sample train 1
            Train train1 = new Train();
            train1.setTrainNumber("12345");
            train1.setTrainName("Rajdhani Express");
            train1.setSourceStation("New Delhi");
            train1.setDestinationStation("Mumbai Central");

            TrainClass ac1 = new TrainClass();
            ac1.setClassType("1AC");
            ac1.setTotalSeats(50);
            ac1.setFare(2500.0);
            ac1.setTrain(train1);

            TrainClass ac2 = new TrainClass();
            ac2.setClassType("2AC");
            ac2.setTotalSeats(100);
            ac2.setFare(1800.0);
            ac2.setTrain(train1);

            TrainClass ac3 = new TrainClass();
            ac3.setClassType("3AC");
            ac3.setTotalSeats(150);
            ac3.setFare(1200.0);
            ac3.setTrain(train1);

            train1.setClasses(Arrays.asList(ac1, ac2, ac3));

            // Create sample train 2
            Train train2 = new Train();
            train2.setTrainNumber("54321");
            train2.setTrainName("Shatabdi Express");
            train2.setSourceStation("Chennai Central");
            train2.setDestinationStation("Bangalore City");

            TrainClass cc = new TrainClass();
            cc.setClassType("CC");
            cc.setTotalSeats(80);
            cc.setFare(800.0);
            cc.setTrain(train2);

            TrainClass ec = new TrainClass();
            ec.setClassType("EC");
            ec.setTotalSeats(120);
            ec.setFare(600.0);
            ec.setTrain(train2);

            train2.setClasses(Arrays.asList(cc, ec));

            trainRepository.saveAll(Arrays.asList(train1, train2));
            log.info("Sample train data initialized successfully");
        }
    }
}