package com.example.IAM_SERVER.Identity.Domain.Exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.UnprocessableEntityException;

public class IdentityConfigurationException extends UnprocessableEntityException {
    public IdentityConfigurationException(String errorCode, String message) {
        super(errorCode, message);
    }
}
