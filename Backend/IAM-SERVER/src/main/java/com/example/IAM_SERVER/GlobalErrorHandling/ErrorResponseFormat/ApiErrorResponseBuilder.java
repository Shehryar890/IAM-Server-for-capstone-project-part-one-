package com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat;

import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.List;
import java.util.Objects;

public final class ApiErrorResponseBuilder {

    private URI type;
    private String title;
    private int status;
    private String detail;
    private URI instance;
    private String code;
    private String traceId;
    private List<FieldErrorResponse> errors;

    private ApiErrorResponseBuilder() {
    }

    public static ApiErrorResponseBuilder builder() {
        return new ApiErrorResponseBuilder();
    }

    public ApiErrorResponseBuilder type(URI type) {
        this.type = type;
        return this;
    }

    public ApiErrorResponseBuilder title(String title) {
        this.title = title;
        return this;
    }

    public ApiErrorResponseBuilder status(int status) {
        this.status = status;
        return this;
    }

    public ApiErrorResponseBuilder detail(String detail) {
        this.detail = detail;
        return this;
    }

    public ApiErrorResponseBuilder instance(URI instance) {
        this.instance = instance;
        return this;
    }

    public ApiErrorResponseBuilder code(String code) {
        this.code = code;
        return this;
    }

    public ApiErrorResponseBuilder traceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public ApiErrorResponseBuilder errors(List<FieldErrorResponse> errors) {
        this.errors = errors == null ? null : List.copyOf(errors);
        return this;
    }

    public ApiErrorResponse build() {

        if (title == null || title.isBlank()) {
            throw new IllegalStateException("Problem title is required.");
        }

        if (status < 400 || status > 599) {
            throw new IllegalStateException("Invalid error response status.");
        }

        if (detail == null || detail.isBlank()) {
            throw new IllegalStateException("Problem detail is required.");
        }

        if (code == null || code.isBlank()) {
            throw new IllegalStateException("Error code is required.");
        }

        return new ApiErrorResponse(
                type,
                title,
                status,
                detail,
                instance,
                code,
                traceId,
                errors
        );
    }
}