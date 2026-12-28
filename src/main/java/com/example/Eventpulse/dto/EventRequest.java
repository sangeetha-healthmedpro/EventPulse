package com.example.Eventpulse.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EventRequest {
    private String title;
    private String description;
    private String location;
    private LocalDateTime eventDate;
    private String category;
    private String organizerId;
    private String status;
}