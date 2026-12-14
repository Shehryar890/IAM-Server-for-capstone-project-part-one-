package com.example.IAM_SERVER.Clients.Domain.Exceptions;

public final class InvalidSecretTokenAuthMethodException
        extends RuntimeException {

    public InvalidSecretTokenAuthMethodException(String message) {
        super(message);
    }
}