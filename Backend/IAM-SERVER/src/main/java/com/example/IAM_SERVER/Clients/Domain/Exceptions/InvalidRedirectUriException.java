package com.example.IAM_SERVER.Clients.Domain.Exceptions;

public class InvalidRedirectUriException extends RuntimeException {

    public InvalidRedirectUriException(String message) {
        super(message);
    }
}