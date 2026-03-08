package com.railway.passenger_service.repository;

import com.railway.passenger_service.model.PassengerDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PassengerRepository extends MongoRepository<PassengerDocument, String> {

    Optional<PassengerDocument> findByPnr(String pnr);

    void deleteByPnr(String pnr);
}