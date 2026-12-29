package com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects;

import java.util.LinkedHashMap;
import java.util.Map;

public record ValidatorConfigurationSchema(Map<String, Object> value) {
    public ValidatorConfigurationSchema {
        if (value == null || !value.containsKey("fields") || !(value.get("fields") instanceof java.util.List<?>)) {
            throw new IllegalArgumentException("Validator configuration schema must contain a fields array");
        }
        value = Map.copyOf(new LinkedHashMap<>(value));
    }
}
