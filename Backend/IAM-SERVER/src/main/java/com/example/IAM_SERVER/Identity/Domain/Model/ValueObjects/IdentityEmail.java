package com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects;

public record IdentityEmail(String value) {
    public IdentityEmail {
        if (value != null) {
            if (value.isBlank() || value.length() > 254 || !value.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                throw new IllegalArgumentException("Invalid email address");
            }
            value = value.trim().toLowerCase(java.util.Locale.ROOT);
        }
    }
}
