package com.example.IAM_SERVER.Clients.Domain.Exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.ConflictException;

public class ClientConflictException extends ConflictException {

    public ClientConflictException(String errorCode, String message) {
        super(errorCode, message);
    }
}