package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.in.Controller;

import com.example.IAM_SERVER.Clients.DTOS.Controller.CreateClientRequest;
import com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate.Client;
import com.example.IAM_SERVER.Clients.Domain.port.in.web.CreateClientUseCase;
import com.example.IAM_SERVER.Clients.application.Services.CreateClientCommand;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class CreateClientController {
    private final CreateClientUseCase createClientUseCase;

    @PostMapping
    public ResponseEntity<Client> createClient(
            @RequestBody CreateClientRequest request
    ) {

        // Convert HTTP request DTO into application command.
        CreateClientCommand command = new CreateClientCommand(
                request.realmId(),
                request.clientId(),
                request.name(),
                request.clientType(),
                request.redirectUris(),
                request.scopes(),
                request.authenticationMethodId(),
                request.authenticationMethodData()
        );

        // Execute application use case.
        Client createdClient = createClientUseCase.execute(command);

        // Return successful response.
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdClient);
    }
}