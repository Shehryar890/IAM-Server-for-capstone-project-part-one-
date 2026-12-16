package com.example.IAM_SERVER.Clients.Domain.Model.Entity;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.InvalidOauthScopeException;

import java.time.Instant;
import java.util.UUID;

public final class OauthScope {

    private final UUID id;
    private String code;
    private String description;
    private final Instant createdAt;

    private OauthScope(
            UUID id,
            String code,
            String description,
            Instant createdAt
    ) {
        if (id == null) {
            throw new InvalidOauthScopeException(
                    "OAuth scope ID cannot be null."
            );
        }

        if (createdAt == null) {
            throw new InvalidOauthScopeException(
                    "OAuth scope creation timestamp cannot be null."
            );
        }

        this.id = id;
        this.code = validateCode(code);
        this.description = validateDescription(description);
        this.createdAt = createdAt;
    }

    // Create a new OAuth scope
    public static OauthScope create(
            String code,
            String description
    ) {
        return new OauthScope(
                UUID.randomUUID(),
                code,
                description,
                Instant.now()
        );
    }

    // Reconstruct an existing OAuth scope
    public static OauthScope reconstitute(
            UUID id,
            String code,
            String description,
            Instant createdAt
    ) {
        return new OauthScope(
                id,
                code,
                description,
                createdAt
        );
    }

    // Setters
    public void setCode(String code) {
        this.code = validateCode(code);
    }

    public void setDescription(String description) {
        this.description = validateDescription(description);
    }

    // Validations
    private static String validateCode(String code) {
        if (code == null || code.isBlank()) {
            throw new InvalidOauthScopeException(
                    "OAuth scope code cannot be null or blank."
            );
        }

        if (!code.equals(code.trim())) {
            throw new InvalidOauthScopeException(
                    "OAuth scope code cannot contain leading or trailing whitespace."
            );
        }

        if (code.length() > 100) {
            throw new InvalidOauthScopeException(
                    "OAuth scope code cannot exceed 100 characters."
            );
        }

        return code;
    }

    private static String validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new InvalidOauthScopeException(
                    "OAuth scope description cannot be null or blank."
            );
        }

        if (!description.equals(description.trim())) {
            throw new InvalidOauthScopeException(
                    "OAuth scope description cannot contain leading or trailing whitespace."
            );
        }

        if (description.length() > 255) {
            throw new InvalidOauthScopeException(
                    "OAuth scope description cannot exceed 255 characters."
            );
        }

        return description;
    }

    // Getters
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
}