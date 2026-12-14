package com.example.IAM_SERVER.Keys.domain.exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.UnauthorizedException;

public class InvalidJwtTokenException extends UnauthorizedException {

    public InvalidJwtTokenException(String message) {
        super("INVALID_JWT_TOKEN", message);
    }

    public InvalidJwtTokenException(String message, Throwable cause) {
        super("INVALID_JWT_TOKEN", message, cause);
    }
}