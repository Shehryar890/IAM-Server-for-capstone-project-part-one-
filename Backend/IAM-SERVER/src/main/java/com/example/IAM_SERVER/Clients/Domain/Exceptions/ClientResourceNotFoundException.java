package com.example.IAM_SERVER.Clients.Domain.Exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.NotFoundException;

public class ClientResourceNotFoundException extends NotFoundException {

    public ClientResourceNotFoundException(String errorCode, String message) {
        super(errorCode, message);
    }
}