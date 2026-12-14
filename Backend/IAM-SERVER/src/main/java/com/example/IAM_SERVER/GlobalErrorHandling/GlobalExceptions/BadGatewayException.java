package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

public abstract class BadGatewayException extends AppException {

    private static final long serialVersionUID = 1L;

    protected BadGatewayException(
            String errorCode,
            String message
    ) {
        super(errorCode, message);
    }

    protected BadGatewayException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(errorCode, message, cause);
    }
}