package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class TooManyRequestsException extends AppException {

    private static final long serialVersionUID = 1L;

    protected TooManyRequestsException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected TooManyRequestsException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}