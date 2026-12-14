package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class NotFoundException extends AppException {

    private static final long serialVersionUID = 1L;

    protected NotFoundException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected NotFoundException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}