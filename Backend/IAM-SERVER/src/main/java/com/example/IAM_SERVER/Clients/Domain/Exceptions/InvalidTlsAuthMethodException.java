package com.example.IAM_SERVER.Clients.Domain.Exceptions;

public class InvalidTlsAuthMethodException extends RuntimeException {

    public InvalidTlsAuthMethodException(String message) {
        super(message);
    }
}