package com.example.IAM_SERVER.Realm.Exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.BadRequestException;

public class RealmDomainValidationException extends BadRequestException {

    public RealmDomainValidationException(String message) {
        super("REALM_DOMAIN_VALIDATION_FAILED", message);
    }
}