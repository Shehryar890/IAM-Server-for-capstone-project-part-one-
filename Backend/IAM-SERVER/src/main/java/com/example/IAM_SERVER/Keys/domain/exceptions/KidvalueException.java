package com.example.IAM_SERVER.Keys.domain.exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.BadRequestException;

public class KidvalueException extends BadRequestException {

    public KidvalueException(String message) {
        super("INVALID_KID_VALUE", message);
    }
}