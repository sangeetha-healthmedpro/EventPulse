package com.example.Eventpulse.service.impl;

import com.example.Eventpulse.dto.TicketTierRequest;
import com.example.Eventpulse.dto.TicketTierResponse;
import com.example.Eventpulse.entity.TicketTierEntity;
import com.example.Eventpulse.exception.ResourceNotFoundException;
import com.example.Eventpulse.repository.EventRepository;
import com.example.Eventpulse.repository.TicketTierRepository;
import com.example.Eventpulse.service.TicketTierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketTierImpl implements TicketTierService {

    @Autowired
    private TicketTierRepository ticketTierRepository;

    @Autowired
    private EventRepository eventRepository; // To verify event exists

    @Override
    public TicketTierResponse createTicketTier(String eventId, TicketTierRequest request) {
        // 1. Verify the event exists
        if (!eventRepository.existsById(eventId)) {
            throw new ResourceNotFoundException("Event not found with id: " + eventId);
        }

        // 2. Validate business rules
        if (request.getPrice() == null || request.getPrice().signum() < 0) {
            throw new IllegalArgumentException("Ticket price cannot be negative");
        }
        if (request.getTotalQuantity() <= 0) {
            throw new IllegalArgumentException("Ticket quantity must be greater than zero");
        }

        // 3. Create and save entity
        TicketTierEntity entity = new TicketTierEntity();
        entity.setEventId(eventId);
        entity.setTierName(request.getTierName());
        entity.setPrice(request.getPrice());
        entity.setTotalQuantity(request.getTotalQuantity());
        entity.setAvailableQuantity(request.getTotalQuantity()); // Initially, all are available

        TicketTierEntity saved = ticketTierRepository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public List<TicketTierResponse> getTicketTiersByEvent(String eventId) {
        // Verify event exists first
        if (!eventRepository.existsById(eventId)) {
            throw new ResourceNotFoundException("Event not found with id: " + eventId);
        }

        List<TicketTierEntity> tiers = ticketTierRepository.findByEventId(eventId);
        return tiers.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    private TicketTierResponse mapToResponse(TicketTierEntity entity) {
        return new TicketTierResponse(
                entity.getId(),
                entity.getEventId(),
                entity.getTierName(),
                entity.getPrice(),
                entity.getTotalQuantity(),
                entity.getAvailableQuantity()
        );
    }
}