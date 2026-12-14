package com.example.IAM_SERVER.Realm.Adapter.in.Rest.Controllers;

import com.example.IAM_SERVER.Realm.Domain.Model.Realm;

import com.example.IAM_SERVER.Realm.Domain.Port.in.RegisterRealmUseCase;
import com.example.IAM_SERVER.Realm.Dtos.IncomingRequestDtos.CreateRealmRequest;
import com.example.IAM_SERVER.Realm.Dtos.ServiceLayerin.RegisterRealmCommand;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/realms")
@RequiredArgsConstructor
public class CreateRealmController {

    private final RegisterRealmUseCase registerRealmUseCase;

    @PostMapping
    public ResponseEntity<Realm> createRealm(
            @Valid @RequestBody CreateRealmRequest request
    ) {

        RegisterRealmCommand command = new RegisterRealmCommand(
                request.name(),
                request.realmKey(),
                request.description()
        );

        Realm createdRealm = registerRealmUseCase.execute(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdRealm);
    }
}