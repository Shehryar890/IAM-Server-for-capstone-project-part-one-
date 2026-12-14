package com.example.IAM_SERVER.Clients.Domain.Exceptions;

public class InvalidOauthScopeException extends RuntimeException {

    public InvalidOauthScopeException(String message) {
        super(message);
    }
}