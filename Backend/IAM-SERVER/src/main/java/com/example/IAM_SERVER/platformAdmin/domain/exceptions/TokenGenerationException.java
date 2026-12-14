package com.example.IAM_SERVER.platformAdmin.domain.exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.InternalServerException;

public class TokenGenerationException extends InternalServerException {

    public TokenGenerationException(String message ) {
        super("TOKEN_GENERATION_FAILED", message);
    }
}