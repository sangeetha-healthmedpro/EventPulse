package com.example.Eventpulse.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TicketTierRequest {
    private String tierName; // e.g., "VIP", "Regular"
    private BigDecimal price;
    private int totalQuantity;
}