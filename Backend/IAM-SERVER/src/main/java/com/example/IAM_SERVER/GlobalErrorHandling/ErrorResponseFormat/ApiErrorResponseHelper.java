package com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat;

import com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat.ApiErrorResponse;
import com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat.ApiErrorResponseBuilder;
import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.AppException;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.net.URI;

public final class ApiErrorResponseHelper {

    private static final Logger log =
            LoggerFactory.getLogger(ApiErrorResponseHelper.class);

    private static final String REQUEST_ID = "requestId";

    private static final URI PROBLEM_TYPE = URI.create("about:blank");

    private ApiErrorResponseHelper() {
        throw new UnsupportedOperationException(
                "Utility class cannot be instantiated."
        );
    }

    public static ResponseEntity<ApiErrorResponse> buildErrorResponse(
            AppException exception,
            HttpStatus status,
            HttpServletRequest request
    ) {

        String requestId = MDC.get(REQUEST_ID);

        boolean isServerError = status.is5xxServerError();

        String detail = isServerError
                ? "An unexpected server error occurred."
                : exception.getMessage();

        if (isServerError) {

            log.error(
                    "Server-side application failure. requestId={}, method={}, path={}, status={}, errorCode={}",
                    requestId,
                    request.getMethod(),
                    request.getRequestURI(),
                    status.value(),
                    exception.getErrorCode(),
                    exception
            );

        } else {

            log.warn(
                    "Application request rejected. requestId={}, method={}, path={}, status={}, errorCode={}",
                    requestId,
                    request.getMethod(),
                    request.getRequestURI(),
                    status.value(),
                    exception.getErrorCode()
            );
        }

        ApiErrorResponse response = ApiErrorResponseBuilder.builder()
                .type(PROBLEM_TYPE)
                .title(status.getReasonPhrase())
                .status(status.value())
                .detail(detail)
                .instance(URI.create(request.getRequestURI()))
                .code(exception.getErrorCode())
                .traceId(requestId)
                .errors(exception.getErrors())
                .build();

        return ResponseEntity
                .status(status)
                .body(response);
    }
}