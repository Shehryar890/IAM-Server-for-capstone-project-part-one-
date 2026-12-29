package com.example.IAM_SERVER.Identity.Domain.Exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.BadRequestException;

public class IdentityDomainException extends BadRequestException {
    public IdentityDomainException(String errorCode, String message) {
        super(errorCode, message);
    }
}
