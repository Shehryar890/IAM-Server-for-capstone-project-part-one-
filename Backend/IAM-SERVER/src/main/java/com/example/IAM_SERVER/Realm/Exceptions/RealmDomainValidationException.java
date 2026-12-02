package com.example.IAM_SERVER.Realm.Exceptions;

public class RealmDomainValidationException extends  RuntimeException{

    public RealmDomainValidationException (String message){
        super(message);
    }
}