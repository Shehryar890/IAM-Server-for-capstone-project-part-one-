package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

public enum AuthMethodType {

    PRIVATE_KEY_JWT("private_key_jwt"),
    CLIENT_SECRET_BASIC("client_secret_basic");

    private final String code;

    AuthMethodType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static AuthMethodType fromCode(String code) {

        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException(
                    "Authentication method code cannot be null or blank."
            );
        }

        for (AuthMethodType type : values()) {

            if (type.code.equals(code)) {
                return type;
            }
        }

        throw new IllegalArgumentException(
                "Unsupported authentication method code: " + code
        );
    }
}