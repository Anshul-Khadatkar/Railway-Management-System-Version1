package com.railway.train_service.repository;

import com.railway.train_service.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainRepository extends JpaRepository<Train, Long> {

    @Query("SELECT t FROM Train t WHERE t.sourceStation = :source AND t.destinationStation = :destination")
    List<Train> findBySourceStationAndDestinationStation(@Param("source") String source,
            @Param("destination") String destination);

    boolean existsByTrainNumber(String trainNumber);
}