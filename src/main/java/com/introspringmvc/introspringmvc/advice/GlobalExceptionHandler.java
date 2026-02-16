package com.introspringmvc.introspringmvc.advice;

import com.introspringmvc.introspringmvc.config.ApiResponse;
import com.introspringmvc.introspringmvc.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handlerResourceNotFound(ResourceNotFoundException e)
    {
    ApiResponse<String> apiResponse = new ApiResponse<>(
            false,
            e.getMessage(),
            null,
            LocalDateTime.now()
    );
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponse);

    }
}
