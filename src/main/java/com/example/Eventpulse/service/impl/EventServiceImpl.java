package com.example.Eventpulse.service.impl;

import com.example.Eventpulse.dto.EventRequest;
import com.example.Eventpulse.dto.EventResponse;
import com.example.Eventpulse.entity.EventEntity;
import com.example.Eventpulse.exception.ResourceNotFoundException;
import com.example.Eventpulse.repository.EventRepository;
import com.example.Eventpulse.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepository;

    @Override
    public EventResponse createEvent(EventRequest request) {
        if (request.getTitle() == null || request.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Event title cannot be empty");
        }

        EventEntity entity = new EventEntity();
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setLocation(request.getLocation());
        entity.setEventDate(request.getEventDate());
        entity.setCategory(request.getCategory());
        entity.setOrganizerId(request.getOrganizerId());
        entity.setStatus(request.getStatus() != null ? request.getStatus() : "ACTIVE");

        EventEntity saved = eventRepository.save(entity);
        return mapToResponse(saved);
    }

    @Override
    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EventResponse getEventById(String id) {
        EventEntity entity = eventRepository.findById(id).orElse(null);
        if (entity == null) {
            throw new ResourceNotFoundException("Event not found with id: " + id);
        }
        return mapToResponse(entity);
    }

    @Override
    public EventResponse updateEvent(String id, EventRequest request) {
        EventEntity existing = eventRepository.findById(id).orElse(null);
        if (existing == null) {
            throw new ResourceNotFoundException("Event not found with id: " + id);
        }

        // Update only non-null fields or all fields as per requirement
        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setLocation(request.getLocation());
        existing.setEventDate(request.getEventDate());
        existing.setCategory(request.getCategory());
        existing.setStatus(request.getStatus());

        EventEntity updated = eventRepository.save(existing);
        return mapToResponse(updated);
    }

    @Override
    public void deleteEvent(String id) {
        EventEntity existing = eventRepository.findById(id).orElse(null);
        if (existing == null) {
            throw new ResourceNotFoundException("Event not found with id: " + id);
        }
        eventRepository.delete(existing);
    }

    private EventResponse mapToResponse(EventEntity entity) {
        return new EventResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getLocation(),
                entity.getEventDate(),
                entity.getCategory(),
                entity.getOrganizerId(),
                entity.getStatus()
        );
    }
}