package com.example.studentapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class SuccessResponseDTO {

    private String message;
    private int status;
    private LocalDateTime timestamp;


    public SuccessResponseDTO(String message, int status, LocalDateTime timestamp) {
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }


}