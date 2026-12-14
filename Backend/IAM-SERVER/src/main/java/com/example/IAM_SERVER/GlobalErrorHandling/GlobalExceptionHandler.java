package com.example.IAM_SERVER.GlobalErrorHandling;

import com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat.ApiErrorResponse;
import com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat.ApiErrorResponseBuilder;
import com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponseFormat.FieldErrorResponse;

import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.*;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;


@RestControllerAdvice
@Order(2)
public class GlobalExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    private static final String REQUEST_ID = "requestId";

    private static final URI PROBLEM_TYPE = URI.create("about:blank");


    // =========================================================
    // 1. CUSTOM APPLICATION EXCEPTION HANDLERS
    // =========================================================


    // HTTP 400 - Bad Request
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiErrorResponse> handleBadRequest(
            BadRequestException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.BAD_REQUEST,
                request
        );
    }


    // HTTP 401 - Unauthorized
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiErrorResponse> handleUnauthorized(
            UnauthorizedException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.UNAUTHORIZED,
                request
        );
    }


    // HTTP 403 - Forbidden
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiErrorResponse> handleForbidden(
            ForbiddenException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.FORBIDDEN,
                request
        );
    }


    // HTTP 404 - Not Found
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(
            NotFoundException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.NOT_FOUND,
                request
        );
    }


    // HTTP 405 - Method Not Allowed
    @ExceptionHandler(MethodNotAllowedException.class)
    public ResponseEntity<ApiErrorResponse> handleMethodNotAllowed(
            MethodNotAllowedException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.METHOD_NOT_ALLOWED,
                request
        );
    }


    // HTTP 409 - Conflict
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiErrorResponse> handleConflict(
            ConflictException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.CONFLICT,
                request
        );
    }


    // HTTP 410 - Gone
    @ExceptionHandler(GoneException.class)
    public ResponseEntity<ApiErrorResponse> handleGone(
            GoneException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.GONE,
                request
        );
    }


    // HTTP 415 - Unsupported Media Type
    @ExceptionHandler(UnsupportedMediaTypeException.class)
    public ResponseEntity<ApiErrorResponse> handleUnsupportedMediaType(
            UnsupportedMediaTypeException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                request
        );
    }


    // HTTP 422 - Unprocessable Entity
    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<ApiErrorResponse> handleUnprocessableEntity(
            UnprocessableEntityException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.UNPROCESSABLE_ENTITY,
                request
        );
    }


    // HTTP 429 - Too Many Requests
    @ExceptionHandler(TooManyRequestsException.class)
    public ResponseEntity<ApiErrorResponse> handleTooManyRequests(
            TooManyRequestsException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.TOO_MANY_REQUESTS,
                request
        );
    }


    // HTTP 500 - Internal Server Error
    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ApiErrorResponse> handleInternalServerError(
            InternalServerException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.INTERNAL_SERVER_ERROR,
                request
        );
    }


    // HTTP 502 - Bad Gateway
    @ExceptionHandler(BadGatewayException.class)
    public ResponseEntity<ApiErrorResponse> handleBadGateway(
            BadGatewayException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.BAD_GATEWAY,
                request
        );
    }


    // HTTP 503 - Service Unavailable
    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<ApiErrorResponse> handleServiceUnavailable(
            ServiceUnavailableException exception,
            HttpServletRequest request
    ) {

        return buildErrorResponse(
                exception,
                HttpStatus.SERVICE_UNAVAILABLE,
                request
        );
    }


    // =========================================================
    // 2. SPRING FRAMEWORK EXCEPTION HANDLERS
    // =========================================================


    // Handles @Valid request DTO validation failures.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(
            MethodArgumentNotValidException exception,
            HttpServletRequest request
    ) {

        String requestId = MDC.get(REQUEST_ID);

        List<FieldErrorResponse> errors =
                exception.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(error -> new FieldErrorResponse(
                                error.getField(),
                                error.getCode(),
                                error.getDefaultMessage()
                        ))
                        .toList();

        log.warn(
                "Request validation failed. requestId={}, method={}, path={}, errorCount={}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                errors.size()
        );

        ApiErrorResponse response = ApiErrorResponseBuilder.builder()
                .type(PROBLEM_TYPE)
                .title(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .status(HttpStatus.BAD_REQUEST.value())
                .detail("One or more request fields are invalid.")
                .instance(URI.create(request.getRequestURI()))
                .code("VALIDATION_FAILED")
                .traceId(requestId)
                .errors(errors)
                .build();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }


    // Handles malformed JSON and unreadable request bodies.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> handleUnreadableRequest(
            HttpMessageNotReadableException exception,
            HttpServletRequest request
    ) {

        String requestId = MDC.get(REQUEST_ID);

        log.warn(
                "Request body could not be read. requestId={}, method={}, path={}",
                requestId,
                request.getMethod(),
                request.getRequestURI()
        );

        ApiErrorResponse response = ApiErrorResponseBuilder.builder()
                .type(PROBLEM_TYPE)
                .title(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .status(HttpStatus.BAD_REQUEST.value())
                .detail("The request body is missing or malformed.")
                .instance(URI.create(request.getRequestURI()))
                .code("INVALID_REQUEST_BODY")
                .traceId(requestId)
                .build();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }


    // Handles ResponseStatusException.
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiErrorResponse> handleResponseStatusException(
            ResponseStatusException exception,
            HttpServletRequest request
    ) {

        int statusCode = exception.getStatusCode().value();

        // Problem responses must use an error status (400-599).
        HttpStatus status = exception.getStatusCode().isError()
                ? HttpStatus.valueOf(statusCode)
                : HttpStatus.INTERNAL_SERVER_ERROR;

        String requestId = MDC.get(REQUEST_ID);

        log.warn(
                "Request rejected with HTTP status. requestId={}, method={}, path={}, status={}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                status.value()
        );

        ApiErrorResponse response = ApiErrorResponseBuilder.builder()
                .type(PROBLEM_TYPE)
                .title(status.getReasonPhrase())
                .status(status.value())
                .detail("The request could not be processed.")
                .instance(URI.create(request.getRequestURI()))
                .code("REQUEST_REJECTED")
                .traceId(requestId)
                .build();

        return ResponseEntity
                .status(status)
                .body(response);
    }


    // =========================================================
    // 3. FALLBACK HANDLER
    // =========================================================


    // Handles unexpected exceptions reaching Spring MVC.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnexpectedException(
            Exception exception,
            HttpServletRequest request
    ) {

        String requestId = MDC.get(REQUEST_ID);

        log.error(
                "Unexpected request failure. requestId={}, method={}, path={}",
                requestId,
                request.getMethod(),
                request.getRequestURI(),
                exception
        );

        ApiErrorResponse response = ApiErrorResponseBuilder.builder()
                .type(PROBLEM_TYPE)
                .title(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .detail("An unexpected error occurred.")
                .instance(URI.create(request.getRequestURI()))
                .code("INTERNAL_SERVER_ERROR")
                .traceId(requestId)
                .build();

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }


    // =========================================================
    // 4. COMMON HELPER METHOD
    // =========================================================


    private ResponseEntity<ApiErrorResponse> buildErrorResponse(
            AppException exception,
            HttpStatus status,
            HttpServletRequest request
    ) {

        String requestId = MDC.get(REQUEST_ID);

        String detail = exception.getMessage();

        if (status.is5xxServerError()) {

            detail = "An unexpected server error occurred.";

            log.error(
                    "Server-side application failure. requestId={}, method={}, path={}, errorCode={}",
                    requestId,
                    request.getMethod(),
                    request.getRequestURI(),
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
                .build();

        return ResponseEntity
                .status(status)
                .body(response);
    }

}