package com.example.IAM_SERVER.Clients.Domain.Model.valueobjects;


import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidSecretTokenAuthMethodException;

public record SecretHash(String value) {

    public SecretHash {
        if (value == null || value.isBlank()) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Secret hash cannot be null or blank."
            );
        }

        if (!value.equals(value.trim())) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Secret hash cannot contain leading or trailing whitespace."
            );
        }

        if (value.length() > 255) {
            throw new InvalidSecretTokenAuthMethodException(
                    "Secret hash cannot exceed 255 characters."
            );
        }
    }
}