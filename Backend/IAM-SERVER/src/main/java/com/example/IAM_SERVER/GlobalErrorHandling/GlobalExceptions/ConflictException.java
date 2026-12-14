package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class ConflictException extends AppException {

    private static final long serialVersionUID = 1L;

    protected ConflictException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected ConflictException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}