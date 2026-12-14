package com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions;

import com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat.FieldErrorResponse;
import lombok.Getter;

import java.util.List;

@Getter
public abstract class AppException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final List<FieldErrorResponse> errors;
    private final String errorCode;

    protected AppException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.errors = null;
    }

    protected AppException(
            String errorCode,
            String message,
            Throwable cause
    ) {
        super(message, cause);
        this.errorCode = errorCode;
        this.errors = null;
    }

    protected AppException(
            String errorCode,
            String message,
            List<FieldErrorResponse> errors
    ) {
        super(message);
        this.errorCode = errorCode;
        this.errors = errors == null ? null : List.copyOf(errors);
    }
}