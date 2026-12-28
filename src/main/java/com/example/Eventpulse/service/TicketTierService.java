package com.example.Eventpulse.service;

import com.example.Eventpulse.dto.TicketTierRequest;
import com.example.Eventpulse.dto.TicketTierResponse;
import java.util.List;

public interface TicketTierService {
    TicketTierResponse createTicketTier(String eventId, TicketTierRequest request);
    List<TicketTierResponse> getTicketTiersByEvent(String eventId);
}