package com.example.IAM_SERVER.platformAdmin.domain.exceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.ConflictException;

public class PlatformAdminAlreadyExistsException extends ConflictException {

    public PlatformAdminAlreadyExistsException(String message) {
        super("PLATFORM_ADMIN_ALREADY_EXISTS", message);
    }
}