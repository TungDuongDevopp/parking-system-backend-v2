package com.parkingsystem.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INTERNAL_SERVER_ERROR(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "An unexpected error occurred"
    ),

    INVALID_REQUEST(
            HttpStatus.BAD_REQUEST,
            "Invalid request"
    ),

    // Resource
    RESOURCE_NOT_FOUND(
            HttpStatus.NOT_FOUND,
            "Resource not found"
    ),

    DUPLICATE_RESOURCE(
            HttpStatus.CONFLICT,
            "Resource already exists"
    ),

    // Authentication & Authorization
    UNAUTHORIZED(
            HttpStatus.UNAUTHORIZED,
            "Authentication is required"
    ),

    FORBIDDEN(
            HttpStatus.FORBIDDEN,
            "Access is denied"
    ),

    // Business
    BUSINESS_CONFLICT(
            HttpStatus.CONFLICT,
            "Business state conflict"
    ),
    TOKEN_INVALID(
      HttpStatus.UNAUTHORIZED,
            "Token is invalid"
    ),
    STATE_INVALID(
            HttpStatus.CONFLICT,
            "State is invalid"
    ),
    NOT_OWNER(
            HttpStatus.FORBIDDEN,
            "No ownership rights"
    );

    private final HttpStatus status;
    private final String message;
}
