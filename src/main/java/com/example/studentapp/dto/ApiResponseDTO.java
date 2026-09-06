package com.example.studentapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiResponseDTO {

    private boolean success;
    private String message;
    private Object data;
    private LocalDateTime timestamp;

    public ApiResponseDTO() {
    }

    public ApiResponseDTO(boolean success,
                          String message,
                          Object data) {

        this.success = success;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

}