package com.example.IAM_SERVER.platformAdmin.domain.exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.BadRequestException;

public class InvalidPasswordException extends BadRequestException {

    public InvalidPasswordException(String message) {
        super("INVALID_PASSWORD", message);
    }
}