package com.example.IAM_SERVER.Identity.application.Services;

import com.example.IAM_SERVER.Identity.Domain.Exceptions.IdentityDomainException;
import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;
import com.example.IAM_SERVER.Identity.Domain.Ports.in.Command.CreateIdentityProfileAttributeUseCase;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.IdentityProfileAttributeDefinitionRepositoryPort;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.IdentityProfileDataTypeRepositoryPort;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.RealmProfileSchemaRepositoryPort;
import com.example.IAM_SERVER.Identity.Dto.in.command.CreateIdentityProfileAttributeServiceCommand;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateIdentityProfileAttributeService
        implements CreateIdentityProfileAttributeUseCase {

    private final RealmProfileSchemaRepositoryPort schemaRepository;

    private final IdentityProfileAttributeDefinitionRepositoryPort attributeRepository;

    private final IdentityProfileDataTypeRepositoryPort dataTypeRepository;


    @Override

    public IdentityProfileAttributeDefinition create(
            CreateIdentityProfileAttributeServiceCommand command
    ) {
        UUID realmId = command.realmId();

        // Your existing implementation continues here.


        // 1. Find the profile schema belonging to this realm.
        UUID schemaId = schemaRepository.findSchemaIdByRealmId(realmId)
                .orElseThrow(() -> new IdentityDomainException(
                        "IDENTITY_PROFILE_SCHEMA_NOT_FOUND",
                        "Profile schema was not found for the specified realm."
                ));


        // 2. Verify that the requested data type exists.
        if (!dataTypeRepository.existsById(command.dataTypeId())) {
            throw new IdentityDomainException(
                    "IDENTITY_PROFILE_DATA_TYPE_NOT_FOUND",
                    "The specified profile data type does not exist."
            );
        }


        // 3. Check whether the attribute name already exists.
        if (attributeRepository.existsBySchemaIdAndName(
                schemaId,
                command.name()
        )) {
            throw new IdentityDomainException(
                    "IDENTITY_PROFILE_ATTRIBUTE_NAME_ALREADY_EXISTS",
                    "An attribute with this name already exists in the profile schema."
            );
        }


        // 4. Create the domain aggregate.
        IdentityProfileAttributeDefinition attributeDefinition =
                IdentityProfileAttributeDefinition.create(
                        schemaId,
                        command.dataTypeId(),
                        command.name(),
                        command.required(),
                        command.uniqueValue(),
                        command.editableBy()
                );


        // 5. Persist and return the saved aggregate.
        return attributeRepository.save(attributeDefinition);
    }
}
