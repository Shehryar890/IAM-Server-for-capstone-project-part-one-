package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;


import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidPrivateClientAuthenticationMethodException;

import java.time.Instant;
import java.util.UUID;

public final class PrivateClientAuthenticationMethod {

    private final UUID id;
    private final String code;
    private final String description;
    private final Instant createdAt;
    private final Instant updatedAt;

    private PrivateClientAuthenticationMethod(
            UUID id,
            String code,
            String description,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = validateId(id);
        this.code = validateCode(code);
        this.description = validateDescription(description);
        this.createdAt = validateTimestamp(createdAt, "Creation timestamp");
        this.updatedAt = validateTimestamp(updatedAt, "Update timestamp");
    }

    public static PrivateClientAuthenticationMethod reconstitute(
            UUID id,
            String code,
            String description,
            Instant createdAt,
            Instant updatedAt
    ) {
        return new PrivateClientAuthenticationMethod(
                id,
                code,
                description,
                createdAt,
                updatedAt
        );
    }

    private static UUID validateId(UUID id) {
        if (id == null) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    "Authentication method ID cannot be null."
            );
        }
        return id;
    }

    private static String validateCode(String code) {
        if (code == null || code.isBlank()) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    "Authentication method code cannot be null or blank."
            );
        }

        if (!code.equals(code.trim())) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    "Authentication method code cannot contain leading or trailing whitespace."
            );
        }

        if (code.length() > 100) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    "Authentication method code cannot exceed 100 characters."
            );
        }

        return code;
    }

    private static String validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    "Authentication method description cannot be null or blank."
            );
        }

        if (!description.equals(description.trim())) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    "Authentication method description cannot contain leading or trailing whitespace."
            );
        }

        if (description.length() > 255) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    "Authentication method description cannot exceed 255 characters."
            );
        }

        return description;
    }

    private static Instant validateTimestamp(Instant timestamp, String fieldName) {
        if (timestamp == null) {
            throw new InvalidPrivateClientAuthenticationMethodException(
                    fieldName + " cannot be null."
            );
        }

        return timestamp;
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
