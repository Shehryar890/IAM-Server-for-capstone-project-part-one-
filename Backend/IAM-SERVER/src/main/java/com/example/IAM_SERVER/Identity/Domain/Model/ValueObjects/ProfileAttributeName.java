package com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects;

import com.example.IAM_SERVER.Identity.Domain.Exceptions.IdentityDomainException;

public record ProfileAttributeName(String value) {
    public ProfileAttributeName {
        if (value == null || value.isBlank() || value.length() > 100 || !value.equals(value.trim())) {
            throw new IdentityDomainException("IDENTITY_ATTRIBUTE_NAME_INVALID", "Attribute name must be non-blank and at most 100 characters.");
        }
    }
}
