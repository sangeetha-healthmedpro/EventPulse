package com.example.Eventpulse.repository;

import com.example.Eventpulse.entity.TicketTierEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TicketTierRepository extends MongoRepository<TicketTierEntity, String> {
    List<TicketTierEntity> findByEventId(String eventId);
}