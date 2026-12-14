package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.AppException;

public abstract class GoneException extends AppException {

    private static final long serialVersionUID = 1L;

    protected GoneException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected GoneException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}