package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class UnauthorizedException extends AppException {

    private static final long serialVersionUID = 1L;

    protected UnauthorizedException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected UnauthorizedException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}