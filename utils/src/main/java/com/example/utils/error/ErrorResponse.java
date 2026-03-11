package com.example.utils.error;

import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

public record ErrorResponse(
        HttpStatusCode status,
        String message,
        LocalDateTime timestamp
) {}
