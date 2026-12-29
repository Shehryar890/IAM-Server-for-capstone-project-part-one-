package com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects;

import com.example.IAM_SERVER.Identity.Domain.Exceptions.IdentityConfigurationException;
import java.util.LinkedHashMap;
import java.util.Map;

public record ValidatorConfiguration(Map<String, Object> value) {
    public ValidatorConfiguration {
        if (value == null) throw new IdentityConfigurationException("IDENTITY_VALIDATION_CONFIGURATION_REQUIRED", "Validation configuration cannot be null.");
        value = Map.copyOf(new LinkedHashMap<>(value));
    }
}
