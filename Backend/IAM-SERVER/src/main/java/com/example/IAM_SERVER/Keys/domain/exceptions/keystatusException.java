package com.example.IAM_SERVER.Keys.domain.exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.InternalServerException;

public class keystatusException extends InternalServerException {

    public keystatusException(String message) {
        super("KEY_STATUS_ERROR", message);
    }

    public keystatusException(String message, Throwable cause) {
        super("KEY_STATUS_ERROR", message, cause);
    }
}