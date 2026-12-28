package com.example.Eventpulse.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorRespose {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
}