package com.examly.springapp.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAllExceptions(Exception ex) {
        // Log the full stack trace
        logger.error("Unexpected error occurred", ex);

        return ResponseEntity
                .internalServerError()
                .body(Map.of(
                        "message", "An unexpected error occurred",
                        "error", ex.getMessage(),
                        "stackTrace", ex.getStackTrace()));
    }
}
