package com.example.studentapp.exception;

import com.example.studentapp.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)

    public ErrorResponseDTO handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error -> errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                ));

        return new ErrorResponseDTO(
                "Validation Failed",
                400,
                LocalDateTime.now(),
                errors
        );
    }
    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponseDTO handleStudentNotFound(
            StudentNotFoundException ex) {

        return new ErrorResponseDTO(
                ex.getMessage(),
                404,
                LocalDateTime.now(),
                null
        );
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handleInvalidJson() {

        return new ErrorResponseDTO(
                "Invalid request body. Please provide correct data types.",
                400,
                LocalDateTime.now(),
                null
        );
    }

}
