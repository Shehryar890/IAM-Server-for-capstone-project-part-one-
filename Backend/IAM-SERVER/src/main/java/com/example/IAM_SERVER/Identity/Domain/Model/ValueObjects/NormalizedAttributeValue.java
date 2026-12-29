package com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects;

public record NormalizedAttributeValue(String value) {
    public NormalizedAttributeValue {
        if (value == null || value.isBlank() || !value.equals(value.trim())) {
            throw new IllegalArgumentException("Normalized attribute value cannot be blank or padded");
        }
        value = value.toLowerCase(java.util.Locale.ROOT);
    }
}
