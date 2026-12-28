package com.example.Eventpulse.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "ticket_tiers")
public class TicketTierEntity {
    @Id
    private String id;
    private String eventId;      // Links to EventEntity ID
    private String tierName;     // VIP, Regular, Early Bird
    private BigDecimal price;
    private int totalQuantity;
    private int availableQuantity;
}