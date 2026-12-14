package com.example.IAM_SERVER.Keys.domain.exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.InternalServerException;

public final class SigningKeyCreationException extends InternalServerException {

    public SigningKeyCreationException(String message, Throwable cause) {
        super("SIGNING_KEY_CREATION_FAILED", message, cause);
    }
}