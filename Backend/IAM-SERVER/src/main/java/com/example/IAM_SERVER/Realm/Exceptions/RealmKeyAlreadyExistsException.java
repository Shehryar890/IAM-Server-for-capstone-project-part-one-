package com.example.IAM_SERVER.Realm.Exceptions;


import com.example.IAM_SERVER.GlobalErrorHandling.GlobalExceptions.ConflictException;

public class RealmKeyAlreadyExistsException extends ConflictException {

    public RealmKeyAlreadyExistsException(String message) {
        super("REALM_KEY_ALREADY_EXISTS", message);
    }
}