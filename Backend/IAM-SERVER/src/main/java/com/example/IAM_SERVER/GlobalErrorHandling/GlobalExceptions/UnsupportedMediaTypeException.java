package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class UnsupportedMediaTypeException extends AppException {

    private static final long serialVersionUID = 1L;

    protected UnsupportedMediaTypeException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected UnsupportedMediaTypeException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}