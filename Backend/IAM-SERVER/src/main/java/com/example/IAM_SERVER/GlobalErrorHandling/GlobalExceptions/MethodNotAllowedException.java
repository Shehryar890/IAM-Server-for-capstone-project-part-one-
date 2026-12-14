package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class MethodNotAllowedException extends AppException {

    private static final long serialVersionUID = 1L;

    protected MethodNotAllowedException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected MethodNotAllowedException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}