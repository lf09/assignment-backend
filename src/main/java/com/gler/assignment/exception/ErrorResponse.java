package com.gler.assignment.exception;

public record ErrorResponse(
        String message,
        Integer code
) {
}