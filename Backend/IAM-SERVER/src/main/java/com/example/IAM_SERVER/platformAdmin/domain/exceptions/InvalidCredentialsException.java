package com.example.IAM_SERVER.platformAdmin.domain.exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.UnauthorizedException;

public class InvalidCredentialsException extends UnauthorizedException {

    public InvalidCredentialsException(String message) {
        super("INVALID_CREDENTIALS", message);
    }
}
