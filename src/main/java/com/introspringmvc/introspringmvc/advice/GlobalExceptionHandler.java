package com.introspringmvc.introspringmvc.advice;

import com.introspringmvc.introspringmvc.config.ApiResponse;
import com.introspringmvc.introspringmvc.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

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
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e)
        {
            Map<String, String> errors = e.getBindingResult().getFieldErrors()
                    .stream()
                    .collect(Collectors.toMap(
                            FieldError::getField,
                            err -> err.getDefaultMessage() != null ? err.getDefaultMessage() : "Validation failed",
                            (existing, replacement) -> existing
                    ));
                    ApiResponse<Map<String,String>> apiResponse=new ApiResponse<>(
                            false,
                            "Validation Failed",
                            errors,
                            LocalDateTime.now()
                    );
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse);

        }
        @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleException(Exception e) {
        ApiResponse<String> apiResponse = new ApiResponse<>(
                false,
                "INTERNAL SERVER ERROR",
                e.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
        }
}
