package com.example.IAM_SERVER.Clients.Domain.Exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.BadRequestException;

public class ClientDomainException extends BadRequestException {

    public ClientDomainException(String errorCode, String message) {
        super(errorCode, message);
    }
    public ClientDomainException(String message) {
        super("CLIENT_VALIDATION_FAILED", message);
    }
}