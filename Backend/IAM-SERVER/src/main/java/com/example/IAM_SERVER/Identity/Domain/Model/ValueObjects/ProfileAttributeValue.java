package com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects;

public record ProfileAttributeValue(String value) {
    public ProfileAttributeValue {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Attribute value cannot be blank");
    }
}
