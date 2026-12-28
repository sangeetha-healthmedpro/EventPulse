package com.example.Eventpulse.controller;

import com.example.Eventpulse.dto.TicketTierRequest;
import com.example.Eventpulse.dto.TicketTierResponse;
import com.example.Eventpulse.service.TicketTierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events/{eventId}/tickets")
public class TicketTierController {

    @Autowired
    private TicketTierService ticketTierService;

    @PostMapping
    public ResponseEntity<TicketTierResponse> createTicketTier(
            @PathVariable String eventId,
            @RequestBody TicketTierRequest request) {

        TicketTierResponse response = ticketTierService.createTicketTier(eventId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TicketTierResponse>> getTicketTiers(@PathVariable String eventId) {
        List<TicketTierResponse> tiers = ticketTierService.getTicketTiersByEvent(eventId);
        return new ResponseEntity<>(tiers, HttpStatus.OK);
    }
}