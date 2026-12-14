package com.example.IAM_SERVER.Clients.Domain.Exceptions;

public final class InvalidPrivateClientAuthenticationException
        extends RuntimeException {

    public InvalidPrivateClientAuthenticationException(String message) {
        super(message);
    }
}