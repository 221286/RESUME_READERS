package com.example.ai_service.exception;

import java.time.Instant;

public record ErrorResponse(
        Instant timeStamp,
        int value, String status,
        String error,
        String path
) {
}
