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
@Document(collection = "bookings")
public class BookingEntity {
    @Id
    private String id;
    private String userId;
    private String eventId;
    private String ticketTierId;
    private int quantity;
    private BigDecimal totalAmount;
    private String status; // BOOKED, CANCELLED
}