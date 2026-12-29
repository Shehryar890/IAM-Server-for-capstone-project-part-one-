package com.example.IAM_SERVER.Identity.application.Services;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;

import com.example.IAM_SERVER.Identity.Domain.Ports.in.Command.UpdateIdentityProfileAttributeDefinitionUseCase;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.IdentityProfileAttributeDefinitionRepositoryPort;

import com.example.IAM_SERVER.Identity.Domain.Ports.out.RealmProfileSchemaRepositoryPort;
import com.example.IAM_SERVER.Identity.Dto.in.command.UpdateIdentityProfileAttributeDefinitionCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateIdentityProfileAttributeDefinitionService
        implements UpdateIdentityProfileAttributeDefinitionUseCase {

    private final IdentityProfileAttributeDefinitionRepositoryPort attributeRepository;
    private final RealmProfileSchemaRepositoryPort schemaRepository;

    @Override
    @Transactional
    public IdentityProfileAttributeDefinition execute(
            UpdateIdentityProfileAttributeDefinitionCommand command
    ) {

        // 1. Find the profile schema belonging to the supplied realm.
        UUID schemaId = schemaRepository.findSchemaIdByRealmId(command.realmId())
                .orElseThrow(() ->
                        new IllegalStateException("Profile schema not found for realm")
                );

        // 2. Find the attribute inside that schema.
        IdentityProfileAttributeDefinition attributeDefinition =
                attributeRepository.findByIdAndSchemaId(
                        command.attributeDefinitionId(),
                        schemaId
                ).orElseThrow(() ->
                        new IllegalStateException("Profile attribute definition not found")
                );

        // 3. Check whether another attribute already uses this name.
        String newName = command.name().trim();

        boolean nameChanged = !attributeDefinition.getName().value()
                .equalsIgnoreCase(newName);

        if (nameChanged &&
                attributeRepository.existsBySchemaIdAndName(schemaId, newName)) {

            throw new IllegalStateException(
                    "An attribute with this name already exists"
            );
        }

        // 4. Update the aggregate through its domain method.
        attributeDefinition.update(
                newName,
                command.required(),
                command.uniqueValue(),
                command.editableBy()
        );

        // 5. Persist and return the updated aggregate.
        return attributeRepository.update(attributeDefinition);
    }
}