package com.example.studentapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;
@Getter
@Setter
public class ErrorResponseDTO {
    private String message;
    private int status;
    private LocalDateTime timestamp;
    private Map<String, String> errors;


    public ErrorResponseDTO(String message, int status, LocalDateTime timestamp, Map<String, String> errors ){
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
        this.errors = errors;
    }
}
