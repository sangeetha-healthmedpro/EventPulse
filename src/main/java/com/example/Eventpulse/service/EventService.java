package com.example.Eventpulse.service;

import com.example.Eventpulse.dto.EventRequest;
import com.example.Eventpulse.dto.EventResponse;
import java.util.List;

public interface EventService {
    EventResponse createEvent(EventRequest request);
    List<EventResponse> getAllEvents();
    EventResponse getEventById(String id);
    EventResponse updateEvent(String id, EventRequest request);
    void deleteEvent(String id);
}