package com.example.IAM_SERVER.GlobalErrorHandling.RealmDomainExceptions.RealmDomainExceptionHandlers;

import com.example.IAM_SERVER.GlobalErrorHandling.ErrorResponse;
import com.example.IAM_SERVER.Realm.Exceptions.RealmKeyAlreadyExistsException;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestControllerAdvice(
        basePackages = "com.example.IAM_SERVER.Realm.Adapter.in.Rest.Controller"
)
@Order(1)
public class RealmExceptionHandler {

    @ExceptionHandler(RealmKeyAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleRealmKeyAlreadyExists(
            RealmKeyAlreadyExistsException exception,
            HttpServletRequest request
    ) {

        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                "REALM_KEY_ALREADY_EXISTS",
                "A realm with this key already exists.",
                request.getRequestURI(),
                generateTraceId(),
                List.of()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    private String generateTraceId() {
        return UUID.randomUUID().toString();
    }
}