package com.example.IAM_SERVER.Keys.domain.exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.UnauthorizedException;

public class InvalidRefreshTokenException extends UnauthorizedException {

    public InvalidRefreshTokenException(String message) {
        super("INVALID_REFRESH_TOKEN", message);
    }
}