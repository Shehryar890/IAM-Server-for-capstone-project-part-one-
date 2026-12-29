
package com.example.IAM_SERVER.Identity.application.Services;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;
import com.example.IAM_SERVER.Identity.Domain.Ports.in.Query.GetAllIdentityProfileAttributeDefinitionsUseCase;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.IdentityProfileAttributeDefinitionRepositoryPort;
import com.example.IAM_SERVER.Identity.Domain.Ports.out.RealmProfileSchemaRepositoryPort;
import com.example.IAM_SERVER.Identity.Dto.in.web.ResponseDtos.GetIdentityProfileAttributeDefinitionResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetAllIdentityProfileAttributeDefinitionsService
        implements GetAllIdentityProfileAttributeDefinitionsUseCase {

    private final IdentityProfileAttributeDefinitionRepositoryPort attributeRepository;
    private final RealmProfileSchemaRepositoryPort schemaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<GetIdentityProfileAttributeDefinitionResponse> execute(UUID realmId) {

        // 1. Find schema belonging to the realm
        UUID schemaId = schemaRepository.findSchemaIdByRealmId(realmId)
                .orElseThrow(() ->
                        new IllegalStateException("Profile schema not found for realm")
                );

        // 2. Fetch all attributes belonging to that schema
        List<IdentityProfileAttributeDefinition> attributes =
                attributeRepository.findAllBySchemaId(schemaId);

        // 3. Convert domain objects into response DTOs
        return attributes.stream()
                .map(attribute -> new GetIdentityProfileAttributeDefinitionResponse(
                        attribute.getAttributeDefinitionId(),
                        attribute.getName().value(),
                        attribute.isRequired(),
                        attribute.isUniqueValue(),
                        attribute.getEditableBy()
                ))
                .toList();
    }
}
