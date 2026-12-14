package com.example.IAM_SERVER.Realm.Domain.Model;

import com.example.IAM_SERVER.Realm.Exceptions.RealmDomainValidationException;
import com.example.IAM_SERVER.Realm.Exceptions.RealmDomainValidationException;


import java.util.regex.Pattern;

public record RealmKey(String value) {

    private static final int MAX_LENGTH = 100;

    private static final Pattern NON_BLANK_PATTERN =
            Pattern.compile(".*\\S.*");

    public RealmKey {
        if (value == null) {
            throw new RealmDomainValidationException(
                    "Realm key cannot be null"
            );
        }

        if (!NON_BLANK_PATTERN.matcher(value).matches()) {
            throw new RealmDomainValidationException(
                    "Realm key cannot be blank"
            );
        }

        if (value.length() > MAX_LENGTH) {
            throw new RealmDomainValidationException(
                    "Realm key cannot exceed 100 characters"
            );
        }
    }
}