
package com.example.IAM_SERVER.Identity.Infrastructure.in.Controllers;

import com.example.IAM_SERVER.Identity.Domain.Model.Entity.IdentityProfileAttributeDefinition;
import com.example.IAM_SERVER.Identity.Domain.Ports.in.Command.CreateIdentityProfileAttributeUseCase;
import com.example.IAM_SERVER.Identity.Domain.Ports.in.Command.DeleteIdentityProfileAttributeDefinitionUseCase;
import com.example.IAM_SERVER.Identity.Domain.Ports.in.Query.GetAllIdentityProfileAttributeDefinitionsUseCase;
import com.example.IAM_SERVER.Identity.Domain.Ports.in.Command.UpdateIdentityProfileAttributeDefinitionUseCase;
import com.example.IAM_SERVER.Identity.Dto.in.command.CreateIdentityProfileAttributeServiceCommand;
import com.example.IAM_SERVER.Identity.Dto.in.command.DeleteIdentityProfileAttributeDefinitionCommand;
import com.example.IAM_SERVER.Identity.Dto.in.command.UpdateIdentityProfileAttributeDefinitionCommand;
import com.example.IAM_SERVER.Identity.Dto.in.web.RequestDtos.CreateIdentityProfileAttributeRequest;
import com.example.IAM_SERVER.Identity.Dto.in.web.RequestDtos.UpdateIdentityProfileAttributeDefinitionRequest;
import com.example.IAM_SERVER.Identity.Dto.in.web.ResponseDtos.CreateIdentityProfileAttributeResponse;
import com.example.IAM_SERVER.Identity.Dto.in.web.ResponseDtos.GetIdentityProfileAttributeDefinitionResponse;
import com.example.IAM_SERVER.Identity.Dto.in.web.ResponseDtos.UpdateIdentityProfileAttributeDefinitionResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/identity/profile-attributes")
@RequiredArgsConstructor
public class IdentityProfileAttributeController {

    private final CreateIdentityProfileAttributeUseCase createIdentityProfileAttributeUseCase;
    private final DeleteIdentityProfileAttributeDefinitionUseCase deleteIdentityProfileAttributeDefinitionUseCase;

    private final UpdateIdentityProfileAttributeDefinitionUseCase updateIdentityProfileAttributeDefinitionUseCase;
private final GetAllIdentityProfileAttributeDefinitionsUseCase getAllIdentityProfileAttributeDefinitionsUseCase;
    // CREATE
    @PostMapping
    public ResponseEntity<CreateIdentityProfileAttributeResponse> create(
            @Valid @RequestBody CreateIdentityProfileAttributeRequest request
    ) {

        CreateIdentityProfileAttributeServiceCommand command =
                new CreateIdentityProfileAttributeServiceCommand(
                        request.realmId(),
                        request.dataTypeId(),
                        request.name(),
                        request.required(),
                        request.uniqueValue(),
                        request.editableBy()
                );

        IdentityProfileAttributeDefinition created =
                createIdentityProfileAttributeUseCase.create(command);

        CreateIdentityProfileAttributeResponse response =
                new CreateIdentityProfileAttributeResponse(
                        created.getAttributeDefinitionId(),
                        created.getName().value(),
                        created.isUniqueValue()
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // UPDATE
    @PutMapping("/{attributeDefinitionId}")
    public ResponseEntity<UpdateIdentityProfileAttributeDefinitionResponse> update(
            @PathVariable UUID attributeDefinitionId,
            @Valid @RequestBody UpdateIdentityProfileAttributeDefinitionRequest request
    ) {

        UpdateIdentityProfileAttributeDefinitionCommand command =
                new UpdateIdentityProfileAttributeDefinitionCommand(
                        request.realmId(),
                        attributeDefinitionId,
                        request.name(),
                        request.required(),
                        request.uniqueValue(),
                        request.editableBy()
                );

        IdentityProfileAttributeDefinition updated =
                updateIdentityProfileAttributeDefinitionUseCase.execute(command);

        UpdateIdentityProfileAttributeDefinitionResponse response =
                new UpdateIdentityProfileAttributeDefinitionResponse(
                        updated.getAttributeDefinitionId(),
                        updated.getName().value(),
                        updated.isRequired(),
                        updated.isUniqueValue(),
                        updated.getEditableBy()
                );

        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{attributeDefinitionId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID attributeDefinitionId,
            @RequestParam UUID realmId
    ) {

        DeleteIdentityProfileAttributeDefinitionCommand command =
                new DeleteIdentityProfileAttributeDefinitionCommand(
                        realmId,
                        attributeDefinitionId
                );

        deleteIdentityProfileAttributeDefinitionUseCase.execute(command);

        return ResponseEntity.noContent().build();
    }
    @GetMapping
    public ResponseEntity<List<GetIdentityProfileAttributeDefinitionResponse>> getAll(
            @RequestParam UUID realmId
    ) {

        List<GetIdentityProfileAttributeDefinitionResponse> attributes =
                getAllIdentityProfileAttributeDefinitionsUseCase.execute(realmId);

        return ResponseEntity.ok(attributes);
    }
}
