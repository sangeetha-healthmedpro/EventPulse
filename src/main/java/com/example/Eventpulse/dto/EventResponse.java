package com.example.Eventpulse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class EventResponse {
    private String id;
    private String title;
    private String description;
    private String location;
    private LocalDateTime eventDate;
    private String category;
    private String organizerId;
    private String status;
}