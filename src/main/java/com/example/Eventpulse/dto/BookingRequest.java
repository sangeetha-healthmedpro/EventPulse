package com.example.Eventpulse.dto;

import lombok.Data;

@Data
public class BookingRequest {
    private String userId;
    private String ticketTierId;
    private int quantity;
}