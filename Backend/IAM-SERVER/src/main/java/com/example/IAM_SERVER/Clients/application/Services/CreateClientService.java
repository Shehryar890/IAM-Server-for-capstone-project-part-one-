package com.example.IAM_SERVER.Clients.application.Services;

import com.example.IAM_SERVER.Clients.Domain.Model.Entity.Client;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientScope;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.PrivateClientAuthentication;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.AuthMethodType;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientType;
import com.example.IAM_SERVER.Clients.Domain.Model.valueobjects.RedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientResourceNotFoundException;
import com.example.IAM_SERVER.Clients.Domain.port.in.web.CreateClientUseCase;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.*;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.AuthMethodFactory;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.AuthMethodFactorySelector;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodPersitorFactory.AuthMethodPersister;

import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodPersitorFactory.AuthMethodPersisterSelector;
import com.example.IAM_SERVER.Realm.Domain.Model.Realm;
import com.example.IAM_SERVER.Realm.Domain.Port.Database.RealmDatabasePort;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CreateClientService implements CreateClientUseCase {

    // Realm persistence
    private final RealmDatabasePort realmDatabasePort;

    // Client persistence
    private final ClientRepositoryPort clientRepositoryPort;
    private final ClientRedirectUriRepositoryPort clientRedirectUriRepositoryPort;
    private final ClientScopeRepositoryPort clientScopeRepositoryPort;

    // OAuth scope persistence
    private final OauthScopeRepositoryPort oauthScopeRepositoryPort;

    // Client authentication persistence
    private final PrivateClientAuthenticationMethodRepositoryPort
            privateClientAuthenticationMethodRepositoryPort;

    private final PrivateClientAuthenticationRepositoryPort
            privateClientAuthenticationRepositoryPort;

    // Authentication factory selection
    private final AuthMethodFactorySelector authMethodFactorySelector;

    // Authentication persistence selection
    private final AuthMethodPersisterSelector
            authMethodPersisterSelector;


    @Override
    @Transactional
    public Client execute(CreateClientCommand command) {

        // 1. Fetch and validate Realm.

        Realm realm = realmDatabasePort.findById(command.realmId())
                .orElseThrow(() ->
                        new ClientResourceNotFoundException(
                                "CLIENT_REALM_NOT_FOUND",
                                "Requested realm does not exist."
                        )
                );
        if (!realm.isEnabled()) {
            throw new ClientDomainException(
                    "CLIENT_REALM_DISABLED",
                    "Cannot create a client because the requested realm is disabled."
            );
        }

        // Keep your Realm enabled-state validation here.
        // If the realm is disabled, use ClientConflictException
        // if your policy treats that state as a creation conflict.


        // 2. Validate incoming scope IDs.

        List<UUID> requestedScopeIds = command.scopeIds();

        if (requestedScopeIds == null) {
            throw new ClientDomainException(
                    "CLIENT_SCOPE_IDS_NULL",
                    "OAuth scope IDs cannot be null."
            );
        }

        Set<UUID> uniqueScopeIds = new HashSet<>(requestedScopeIds);

        if (uniqueScopeIds.size() != requestedScopeIds.size()) {
            throw new ClientDomainException(
                    "DUPLICATE_CLIENT_SCOPE_IDS",
                    "Duplicate OAuth scope IDs are not allowed."
            );
        }


        // 3. Fetch and validate requested OAuth scopes.

        List<OauthScope> existingScopes = requestedScopeIds.isEmpty()
                ? List.of()
                : oauthScopeRepositoryPort.findAllByIds(requestedScopeIds);

        Set<UUID> existingScopeIds = existingScopes.stream()
                .map(OauthScope::getId)
                .collect(Collectors.toSet());

        if (!existingScopeIds.equals(uniqueScopeIds)) {
            throw new ClientResourceNotFoundException(
                    "CLIENT_OAUTH_SCOPE_NOT_FOUND",
                    "One or more requested OAuth scopes do not exist."
            );
        }


        // 4. Create and persist Client.

        Client client = Client.create(
                realm.getRealmId(),
                command.clientId(),
                command.name(),
                command.clientType()
        );

        Client savedClient = clientRepositoryPort.save(client);

        UUID savedClientId = savedClient.getId();


        // 5. Create and persist Redirect URIs.

        if (command.redirectUris() == null) {
            throw new ClientDomainException(
                    "CLIENT_REDIRECT_URIS_NULL",
                    "Redirect URIs cannot be null."
            );
        }

        List<ClientRedirectUri> redirectUris = command.redirectUris()
                .stream()
                .map(uri -> ClientRedirectUri.create(
                        savedClientId,
                        new RedirectUri(uri)
                ))
                .toList();

        clientRedirectUriRepositoryPort.saveAll(redirectUris);


        // 6. Create and persist ClientScope associations.

        List<ClientScope> clientScopes = existingScopes.stream()
                .map(scope -> ClientScope.create(
                        savedClientId,
                        scope.getId()
                ))
                .toList();

        clientScopeRepositoryPort.saveAll(clientScopes);


        // 7. Handle private-client authentication.

        if (savedClient.getClientType() == ClientType.PRIVATE) {

            UUID authenticationMethodId =
                    command.authenticationMethodId();

            if (authenticationMethodId == null) {
                throw new ClientDomainException(
                        "CLIENT_AUTH_METHOD_ID_NULL",
                        "Authentication method ID is required for private clients."
                );
            }

            // Find authentication method and obtain its type.

            AuthMethodType authenticationMethodType =
                    privateClientAuthenticationMethodRepositoryPort
                            .findTypeById(authenticationMethodId)
                            .orElseThrow(() ->
                                    new ClientResourceNotFoundException(
                                            "CLIENT_AUTH_METHOD_NOT_FOUND",
                                            "Requested authentication method does not exist."
                                    )
                            );


            // Create client-authentication association.

            PrivateClientAuthentication authentication =
                    PrivateClientAuthentication.create(
                            savedClientId,
                            authenticationMethodId
                    );


            // Persist association and obtain generated ID.

            PrivateClientAuthentication savedAuthentication =
                    privateClientAuthenticationRepositoryPort.save(authentication);


            // Select factory.

            AuthMethodFactory factory =
                    authMethodFactorySelector.getFactory(
                            authenticationMethodType
                    );


            // Create method-specific domain object.

            ClientAuthenticationMethod authenticationConfiguration =
                    factory.create(
                            command.authenticationmethoddata(),
                            savedAuthentication.getId()
                    );


            // Select persister.

            AuthMethodPersister persister =
                    authMethodPersisterSelector.getPersister(
                            authenticationMethodType
                    );


            // Persist method-specific domain object.

            persister.save(authenticationConfiguration);
        }

        return savedClient;
    }
}