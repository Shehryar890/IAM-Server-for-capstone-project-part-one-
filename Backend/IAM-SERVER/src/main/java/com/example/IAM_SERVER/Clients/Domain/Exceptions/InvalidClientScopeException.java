package com.example.IAM_SERVER.Clients.Domain.Exceptions;

public class InvalidClientScopeException extends RuntimeException {

    public InvalidClientScopeException(String message) {
        super(message);
    }
}