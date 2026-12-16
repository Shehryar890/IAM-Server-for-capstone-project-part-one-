
package com.example.IAM_SERVER.Clients.Domain.Model.Entity;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;

import java.util.UUID;

public class ClientPublicKeySupportedAlgorithm {

    private final UUID id;
    private final String code;
    private final String description;

    private ClientPublicKeySupportedAlgorithm(
            UUID id,
            String code,
            String description
    ) {
        this.id = validateId(id);
        this.code = validateCode(code);
        this.description = validateDescription(description);
    }

    public static ClientPublicKeySupportedAlgorithm reconstitute(
            UUID id,
            String code,
            String description
    ) {
        return new ClientPublicKeySupportedAlgorithm(
                id,
                code,
                description
        );
    }

    private UUID validateId(UUID id) {
        if (id == null) {
            throw new ClientDomainException(
                    "Supported algorithm ID cannot be null"
            );
        }

        return id;
    }

    private String validateCode(String code) {
        if (code == null || code.isBlank()) {
            throw new ClientDomainException(
                    "Algorithm code cannot be empty"
            );
        }

        if (code.length() > 20) {
            throw new ClientDomainException(
                    "Algorithm code cannot exceed 20 characters"
            );
        }

        return code;
    }

    private String validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new ClientDomainException(
                    "Algorithm description cannot be empty"
            );
        }

        if (description.length() > 255) {
            throw new ClientDomainException(
                    "Algorithm description cannot exceed 255 characters"
            );
        }

        return description;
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
}
