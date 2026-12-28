package com.example.Eventpulse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TicketTierResponse {
    private String id;
    private String eventId;
    private String tierName;
    private BigDecimal price;
    private int totalQuantity;
    private int availableQuantity;
}