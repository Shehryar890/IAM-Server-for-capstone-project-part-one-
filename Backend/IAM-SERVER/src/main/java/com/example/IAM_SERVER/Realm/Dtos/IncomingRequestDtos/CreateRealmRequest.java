package com.example.IAM_SERVER.Realm.Dtos.ServiceLayerin.IncomingRequestDtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateRealmRequest(

        @NotBlank(message = "Realm name is required.")
        @Size(max = 150, message = "Realm name must not exceed 150 characters.")
        String name,

        @NotBlank(message = "Realm key is required.")
        @Size(max = 100, message = "Realm key must not exceed 100 characters.")
        String realmKey,

        @Size(max = 500, message = "Realm description must not exceed 500 characters.")
        String description

) {
}