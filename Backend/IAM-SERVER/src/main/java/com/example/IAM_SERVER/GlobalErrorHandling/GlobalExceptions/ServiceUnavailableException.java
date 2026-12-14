package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class ServiceUnavailableException extends AppException {

    private static final long serialVersionUID = 1L;

    protected ServiceUnavailableException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected ServiceUnavailableException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}