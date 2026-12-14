package com.example.IAM_SERVER.Keys.domain.exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.BadRequestException;

public class publicKeyvalueException extends BadRequestException {

    public publicKeyvalueException(String message) {
        super("INVALID_PUBLIC_KEY_VALUE", message);
    }
}