
package com.example.IAM_SERVER.Identity.application.Services;

import com.example.IAM_SERVER.Identity.Domain.Ports.in.Command.DeleteIdentityProfileAttributeDefinitionUseCase;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.IdentityProfileAttributeDefinitionRepositoryPort;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.RealmProfileSchemaRepositoryPort;
import com.example.IAM_SERVER.Identity.Dto.in.command.DeleteIdentityProfileAttributeDefinitionCommand;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteIdentityProfileAttributeDefinitionService
        implements DeleteIdentityProfileAttributeDefinitionUseCase {

    private final IdentityProfileAttributeDefinitionRepositoryPort attributeRepository;
    private final RealmProfileSchemaRepositoryPort schemaRepository;

    @Override
    @Transactional
    public void execute(
            DeleteIdentityProfileAttributeDefinitionCommand command
    ) {

        // 1. Find the profile schema belonging to this realm
        UUID schemaId = schemaRepository.findSchemaIdByRealmId(command.realmId())
                .orElseThrow(() ->
                        new IllegalStateException("Profile schema not found for realm")
                );

        // 2. Delete only if the attribute belongs to this schema
        boolean deleted = attributeRepository.deleteByIdAndSchemaId(
                command.attributeDefinitionId(),
                schemaId
        );

        // 3. Handle missing attribute or incorrect realm
        if (!deleted) {
            throw new IllegalStateException(
                    "Profile attribute definition not found for this realm"
            );
        }
    }
}
