package com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects;

public record IdentityUsername(String value) {
    public IdentityUsername {
        if (value == null || value.isBlank() || value.length() > 150) {
            throw new IllegalArgumentException("Username must be non-blank and at most 150 characters");
        }
        if (!value.equals(value.trim())) throw new IllegalArgumentException("Username cannot have surrounding whitespace");
    }
}
