
package com.example.IAM_SERVER.Identity.Domain.Model.Entity;

import com.example.IAM_SERVER.Identity.Domain.Exceptions.IdentityDomainException;
import com.example.IAM_SERVER.Identity.Domain.Model.Enum.EditableBy;
import com.example.IAM_SERVER.Identity.Domain.Model.ValueObjects.ProfileAttributeName;

import java.time.Instant;
import java.util.UUID;

public final class IdentityProfileAttributeDefinition {

    private final UUID attributeDefinitionId;
    private final UUID schemaId;
    private final UUID dataTypeId;

    private  ProfileAttributeName name;
    private boolean required;
    private  boolean uniqueValue;
    private EditableBy editableBy;

    private final Instant createdAt;
    private final Instant updatedAt;


    private IdentityProfileAttributeDefinition(
            UUID attributeDefinitionId,
            UUID schemaId,
            UUID dataTypeId,
            String name,
            boolean required,
            boolean uniqueValue,
            EditableBy editableBy,
            Instant createdAt,
            Instant updatedAt
    ) {

        this.attributeDefinitionId = attributeDefinitionId;
        this.schemaId = require(schemaId, "schemaId");
        this.dataTypeId = require(dataTypeId, "dataTypeId");

        this.name = new ProfileAttributeName(name);
        this.required = required;
        this.uniqueValue = uniqueValue;
        this.editableBy = require(editableBy, "editableBy");

        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }


    /*
     * Factory method for creating a NEW attribute definition.
     *
     * ID and timestamps are null because PostgreSQL
     * generates them during persistence.
     */
    public static IdentityProfileAttributeDefinition create(
            UUID schemaId,
            UUID dataTypeId,
            String name,
            boolean required,
            boolean uniqueValue,
            EditableBy editableBy
    ) {

        return new IdentityProfileAttributeDefinition(
                null,
                schemaId,
                dataTypeId,
                name,
                required,
                uniqueValue,
                editableBy,
                null,
                null
        );
    }


    /*
     * Factory method for reconstructing an EXISTING
     * attribute definition from persistence.
     *
     * All database-generated values must be present.
     */
    public static IdentityProfileAttributeDefinition reconstitute(
            UUID attributeDefinitionId,
            UUID schemaId,
            UUID dataTypeId,
            String name,
            boolean required,
            boolean uniqueValue,
            EditableBy editableBy,
            Instant createdAt,
            Instant updatedAt
    ) {

        return new IdentityProfileAttributeDefinition(
                require(attributeDefinitionId, "attributeDefinitionId"),
                schemaId,
                dataTypeId,
                name,
                required,
                uniqueValue,
                editableBy,
                require(createdAt, "createdAt"),
                require(updatedAt, "updatedAt")
        );
    }
    public void update(
            String name,
            boolean required,
            boolean uniqueValue,
            EditableBy editableBy
    ) {
        this.name = new ProfileAttributeName(name);
        this.required = required;
        this.uniqueValue = uniqueValue;
        this.editableBy = require(editableBy, "editableBy");
    }


    private static <T> T require(T value, String field) {

        if (value == null) {
            throw new IdentityDomainException(
                    "IDENTITY_" + field.toUpperCase() + "_REQUIRED",
                    field + " is required."
            );
        }

        return value;
    }


    public UUID getAttributeDefinitionId() {
        return attributeDefinitionId;
    }

    public UUID getSchemaId() {
        return schemaId;
    }

    public UUID getDataTypeId() {
        return dataTypeId;
    }

    public ProfileAttributeName getName() {
        return name;
    }

    public boolean isRequired() {
        return required;
    }

    public boolean isUniqueValue() {
        return uniqueValue;
    }

    public EditableBy getEditableBy() {
        return editableBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
