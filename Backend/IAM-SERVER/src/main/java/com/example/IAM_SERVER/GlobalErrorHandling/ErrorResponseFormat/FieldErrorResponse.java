package com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat;

public record FieldErrorResponse(
        String field,
        String code,
        String message
) {
}
