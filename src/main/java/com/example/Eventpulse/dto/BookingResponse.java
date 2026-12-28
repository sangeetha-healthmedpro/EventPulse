package com.example.Eventpulse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class BookingResponse {
    private String id;
    private String userId;
    private String eventId;
    private String ticketTierId;
    private int quantity;
    private BigDecimal totalAmount;
    private String status; // BOOKED or CANCELLED
}