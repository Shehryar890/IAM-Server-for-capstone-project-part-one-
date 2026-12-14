package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.AppException;

public abstract class BadRequestException extends AppException {

    private static final long serialVersionUID = 1L;

    protected BadRequestException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected BadRequestException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}