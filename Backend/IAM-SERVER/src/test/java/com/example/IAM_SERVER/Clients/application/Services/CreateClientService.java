package com.example.IAM_SERVER.Clients.application.Services;

import com.example.IAM_SERVER.Clients.DTOS.Controller.ClientAuthenticationRequest;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientResourceNotFoundException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.Client;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientRedirectUri;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.ClientScope;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.PrivateClientAuthentication;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.OauthScope;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.AuthMethodType;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientType;
import com.example.IAM_SERVER.Clients.Domain.port.out.Persistance.Client.*;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodPersitorFactory.AuthMethodPersister;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodPersitorFactory.AuthMethodPersisterSelector;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.AuthMethodFactory;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.AuthMethodFactorySelector;
import com.example.IAM_SERVER.Clients.application.Services.Factories.AuthMethodDomainFactory.ClientAuthenticationMethod;
import com.example.IAM_SERVER.Realm.Domain.Model.Realm;
import com.example.IAM_SERVER.Realm.Domain.Port.Database.RealmDatabasePort;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateClientServiceTest {

    @Mock
    private RealmDatabasePort realmDatabasePort;

    @Mock
    private ClientRepositoryPort clientRepositoryPort;

    @Mock
    private ClientRedirectUriRepositoryPort clientRedirectUriRepositoryPort;

    @Mock
    private ClientScopeRepositoryPort clientScopeRepositoryPort;

    @Mock
    private OauthScopeRepositoryPort oauthScopeRepositoryPort;

    @Mock
    private PrivateClientAuthenticationMethodRepositoryPort
            privateClientAuthenticationMethodRepositoryPort;

    @Mock
    private PrivateClientAuthenticationRepositoryPort
            privateClientAuthenticationRepositoryPort;

    @Mock
    private AuthMethodFactorySelector authMethodFactorySelector;

    @Mock
    private AuthMethodPersisterSelector authMethodPersisterSelector;


    private CreateClientService service;

    private UUID realmId;
    private UUID clientDatabaseId;

    private Realm realm;

    private Client savedClient;

    private Instant now;


    // ---------------------------------------------------------
    // Setup
    // ---------------------------------------------------------

    @BeforeEach
    void setUp() {

        service = new CreateClientService(
                realmDatabasePort,
                clientRepositoryPort,
                clientRedirectUriRepositoryPort,
                clientScopeRepositoryPort,
                oauthScopeRepositoryPort,
                privateClientAuthenticationMethodRepositoryPort,
                privateClientAuthenticationRepositoryPort,
                authMethodFactorySelector,
                authMethodPersisterSelector
        );

        realmId = UUID.randomUUID();
        clientDatabaseId = UUID.randomUUID();

        now = Instant.now();

        realm = mock(Realm.class);
    }


    // ---------------------------------------------------------
    // Helpers
    // ---------------------------------------------------------

    private void stubEnabledRealm() {

        when(realmDatabasePort.findById(realmId))
                .thenReturn(Optional.of(realm));

        when(realm.isEnabled())
                .thenReturn(true);
    }


    private void stubRealmId() {

        when(realm.getRealmId())
                .thenReturn(realmId);
    }


    private void stubDisabledRealm() {

        when(realmDatabasePort.findById(realmId))
                .thenReturn(Optional.of(realm));

        when(realm.isEnabled())
                .thenReturn(false);
    }


    private Client createSavedClient(ClientType type) {

        return Client.reconstitute(
                clientDatabaseId,
                realmId,
                type == ClientType.PRIVATE
                        ? "private-client"
                        : "test-client",
                type == ClientType.PRIVATE
                        ? "Private Client"
                        : "Test Client",
                type,
                now,
                now
        );
    }


    private void stubClientSave(ClientType type) {

        savedClient = createSavedClient(type);

        when(clientRepositoryPort.save(any(Client.class)))
                .thenReturn(savedClient);
    }


    private void configurePrivateClient() {

        stubClientSave(ClientType.PRIVATE);
    }


    private CreateClientCommand publicCommand(
            List<String> redirectUris,
            List<UUID> scopeIds
    ) {

        return new CreateClientCommand(
                realmId,
                "test-client",
                "Test Client",
                ClientType.PUBLIC,
                redirectUris,
                scopeIds,
                null,
                null
        );
    }


    private CreateClientCommand privateCommand(
            UUID authenticationMethodId,
            ClientAuthenticationRequest authenticationRequest
    ) {

        return new CreateClientCommand(
                realmId,
                "private-client",
                "Private Client",
                ClientType.PRIVATE,
                List.of("https://example.com/callback"),
                List.of(),
                authenticationMethodId,
                authenticationRequest
        );
    }


    private OauthScope createScope(UUID id) {

        return OauthScope.reconstitute(
                id,
                "openid",
                "OpenID scope",
                now
        );
    }


    // ---------------------------------------------------------
    // 1. Realm validation
    // ---------------------------------------------------------

    @Test
    void execute_shouldThrowException_whenRealmDoesNotExist() {

        when(realmDatabasePort.findById(realmId))
                .thenReturn(Optional.empty());

        CreateClientCommand command =
                publicCommand(List.of(), List.of());

        assertThrows(
                ClientResourceNotFoundException.class,
                () -> service.execute(command)
        );

        verify(clientRepositoryPort, never())
                .save(any());

        verifyNoInteractions(oauthScopeRepositoryPort);
    }


    @Test
    void execute_shouldThrowException_whenRealmIsDisabled() {

        stubDisabledRealm();

        CreateClientCommand command =
                publicCommand(List.of(), List.of());

        assertThrows(
                ClientDomainException.class,
                () -> service.execute(command)
        );

        verify(clientRepositoryPort, never())
                .save(any());

        verifyNoInteractions(oauthScopeRepositoryPort);
        verifyNoInteractions(clientRedirectUriRepositoryPort);
        verifyNoInteractions(clientScopeRepositoryPort);
    }


    // ---------------------------------------------------------
    // 2. Scope validation
    // ---------------------------------------------------------

    @Test
    void execute_shouldThrowException_whenScopeIdsAreNull() {

        stubEnabledRealm();

        CreateClientCommand command =
                publicCommand(List.of(), null);

        assertThrows(
                ClientDomainException.class,
                () -> service.execute(command)
        );

        verify(clientRepositoryPort, never())
                .save(any());
    }


    @Test
    void execute_shouldThrowException_whenScopeIdsContainDuplicates() {

        stubEnabledRealm();

        UUID scopeId = UUID.randomUUID();

        CreateClientCommand command =
                publicCommand(
                        List.of(),
                        List.of(scopeId, scopeId)
                );

        assertThrows(
                ClientDomainException.class,
                () -> service.execute(command)
        );

        verifyNoInteractions(oauthScopeRepositoryPort);

        verify(clientRepositoryPort, never())
                .save(any());
    }


    @Test
    void execute_shouldThrowException_whenRequestedScopeDoesNotExist() {

        stubEnabledRealm();

        UUID scopeId = UUID.randomUUID();

        when(oauthScopeRepositoryPort.findAllByIds(List.of(scopeId)))
                .thenReturn(List.of());

        CreateClientCommand command =
                publicCommand(List.of(), List.of(scopeId));

        assertThrows(
                ClientResourceNotFoundException.class,
                () -> service.execute(command)
        );

        verify(clientRepositoryPort, never())
                .save(any());
    }


    @Test
    void execute_shouldContinue_whenScopeIdsAreEmpty() {

        stubEnabledRealm();
        stubRealmId();
        stubClientSave(ClientType.PUBLIC);

        CreateClientCommand command =
                publicCommand(List.of(), List.of());

        Client result = service.execute(command);

        assertSame(savedClient, result);

        verify(oauthScopeRepositoryPort, never())
                .findAllByIds(anyList());

        ArgumentCaptor<List<ClientScope>> captor =
                ArgumentCaptor.forClass(List.class);

        verify(clientScopeRepositoryPort)
                .saveAll(captor.capture());

        assertTrue(captor.getValue().isEmpty());
    }


    @Test
    void execute_shouldCreateAssociations_forExistingScopes() {

        stubEnabledRealm();
        stubRealmId();
        stubClientSave(ClientType.PUBLIC);

        UUID firstScopeId = UUID.randomUUID();
        UUID secondScopeId = UUID.randomUUID();

        OauthScope firstScope = createScope(firstScopeId);
        OauthScope secondScope = createScope(secondScopeId);

        List<UUID> requestedIds =
                List.of(firstScopeId, secondScopeId);

        when(oauthScopeRepositoryPort.findAllByIds(requestedIds))
                .thenReturn(List.of(firstScope, secondScope));

        CreateClientCommand command =
                publicCommand(List.of(), requestedIds);

        ArgumentCaptor<List<ClientScope>> captor =
                ArgumentCaptor.forClass(List.class);

        Client result = service.execute(command);

        assertSame(savedClient, result);

        verify(clientScopeRepositoryPort)
                .saveAll(captor.capture());

        List<ClientScope> associations = captor.getValue();

        assertEquals(2, associations.size());

        assertEquals(
                clientDatabaseId,
                associations.get(0).getClientId()
        );

        assertEquals(
                clientDatabaseId,
                associations.get(1).getClientId()
        );

        assertEquals(
                firstScopeId,
                associations.get(0).getScopeId()
        );

        assertEquals(
                secondScopeId,
                associations.get(1).getScopeId()
        );
    }


    // ---------------------------------------------------------
    // 3. Public client creation
    // ---------------------------------------------------------

    @Test
    void execute_shouldCreateAndReturnPublicClient() {

        stubEnabledRealm();
        stubRealmId();
        stubClientSave(ClientType.PUBLIC);

        CreateClientCommand command =
                publicCommand(
                        List.of("https://example.com/callback"),
                        List.of()
                );

        Client result = service.execute(command);

        assertSame(savedClient, result);

        assertEquals(clientDatabaseId, result.getId());
        assertEquals(realmId, result.getRealmId());
        assertEquals(ClientType.PUBLIC, result.getClientType());

        ArgumentCaptor<Client> captor =
                ArgumentCaptor.forClass(Client.class);

        verify(clientRepositoryPort)
                .save(captor.capture());

        Client unsavedClient = captor.getValue();

        assertNull(unsavedClient.getId());

        assertEquals(realmId, unsavedClient.getRealmId());
        assertEquals("test-client", unsavedClient.getClientId());
        assertEquals("Test Client", unsavedClient.getName());
        assertEquals(ClientType.PUBLIC, unsavedClient.getClientType());

        verifyNoInteractions(authMethodFactorySelector);
        verifyNoInteractions(authMethodPersisterSelector);
        verifyNoInteractions(privateClientAuthenticationRepositoryPort);
        verifyNoInteractions(privateClientAuthenticationMethodRepositoryPort);
    }


    // ---------------------------------------------------------
    // 4. Redirect URI handling
    // ---------------------------------------------------------

    @Test
    void execute_shouldThrowException_whenRedirectUrisAreNull() {

        stubEnabledRealm();
        stubRealmId();
        stubClientSave(ClientType.PUBLIC);

        CreateClientCommand command =
                publicCommand(null, List.of());

        assertThrows(
                ClientDomainException.class,
                () -> service.execute(command)
        );

        verify(clientRepositoryPort)
                .save(any(Client.class));

        verify(clientRedirectUriRepositoryPort, never())
                .saveAll(anyList());
    }


    @Test
    void execute_shouldSaveRedirectUriAssociations() {

        stubEnabledRealm();
        stubRealmId();
        stubClientSave(ClientType.PUBLIC);

        List<String> uris = List.of(
                "https://example.com/callback",
                "https://example.com/login"
        );

        CreateClientCommand command =
                publicCommand(uris, List.of());

        ArgumentCaptor<List<ClientRedirectUri>> captor =
                ArgumentCaptor.forClass(List.class);

        service.execute(command);

        verify(clientRedirectUriRepositoryPort)
                .saveAll(captor.capture());

        List<ClientRedirectUri> associations = captor.getValue();

        assertEquals(2, associations.size());

        assertEquals(
                clientDatabaseId,
                associations.get(0).getClientId()
        );

        assertEquals(
                "https://example.com/callback",
                associations.get(0).getRedirectUri().value()
        );

        assertEquals(
                "https://example.com/login",
                associations.get(1).getRedirectUri().value()
        );
    }


    @Test
    void execute_shouldSaveEmptyRedirectUriList_whenListIsEmpty() {

        stubEnabledRealm();
        stubRealmId();
        stubClientSave(ClientType.PUBLIC);

        CreateClientCommand command =
                publicCommand(List.of(), List.of());

        service.execute(command);

        ArgumentCaptor<List<ClientRedirectUri>> captor =
                ArgumentCaptor.forClass(List.class);

        verify(clientRedirectUriRepositoryPort)
                .saveAll(captor.capture());

        assertTrue(captor.getValue().isEmpty());
    }


    @Test
    void execute_shouldPropagateException_whenRedirectUriIsInvalid() {

        stubEnabledRealm();
        stubRealmId();
        stubClientSave(ClientType.PUBLIC);

        CreateClientCommand command =
                publicCommand(
                        List.of("not-an-absolute-uri"),
                        List.of()
                );

        assertThrows(
                RuntimeException.class,
                () -> service.execute(command)
        );

        verify(clientRedirectUriRepositoryPort, never())
                .saveAll(anyList());
    }


    // ---------------------------------------------------------
    // 5. Private client authentication
    // ---------------------------------------------------------

    @Test
    void execute_shouldThrowException_whenPrivateClientAuthenticationIdIsNull() {

        stubEnabledRealm();
        stubRealmId();
        configurePrivateClient();

        CreateClientCommand command =
                privateCommand(null, null);

        assertThrows(
                ClientDomainException.class,
                () -> service.execute(command)
        );

        verifyNoInteractions(privateClientAuthenticationMethodRepositoryPort);
        verifyNoInteractions(authMethodFactorySelector);
        verifyNoInteractions(authMethodPersisterSelector);
    }


    @Test
    void execute_shouldThrowException_whenAuthenticationMethodDoesNotExist() {

        stubEnabledRealm();
        stubRealmId();
        configurePrivateClient();

        UUID authenticationMethodId = UUID.randomUUID();

        when(privateClientAuthenticationMethodRepositoryPort
                .findTypeById(authenticationMethodId))
                .thenReturn(Optional.empty());

        CreateClientCommand command =
                privateCommand(authenticationMethodId, null);

        assertThrows(
                ClientResourceNotFoundException.class,
                () -> service.execute(command)
        );

        verify(privateClientAuthenticationRepositoryPort, never())
                .save(any());

        verifyNoInteractions(authMethodFactorySelector);
        verifyNoInteractions(authMethodPersisterSelector);
    }


    @Test
    void execute_shouldCreatePrivateClientAuthenticationAssociation() {

        stubEnabledRealm();
        stubRealmId();
        configurePrivateClient();

        UUID authenticationMethodId = UUID.randomUUID();
        UUID associationId = UUID.randomUUID();

        when(privateClientAuthenticationMethodRepositoryPort
                .findTypeById(authenticationMethodId))
                .thenReturn(Optional.of(AuthMethodType.CLIENT_SECRET_BASIC));

        PrivateClientAuthentication savedAssociation =
                PrivateClientAuthentication.reconstitute(
                        associationId,
                        clientDatabaseId,
                        authenticationMethodId,
                        now
                );

        when(privateClientAuthenticationRepositoryPort.save(any()))
                .thenReturn(savedAssociation);

        AuthMethodFactory factory = mock(AuthMethodFactory.class);
        AuthMethodPersister persister = mock(AuthMethodPersister.class);

        ClientAuthenticationRequest request =
                new ClientAuthenticationRequest(
                        null,
                        null,
                        null,
                        "test-secret"
                );

        ClientAuthenticationMethod configuration =
                mock(ClientAuthenticationMethod.class);

        when(authMethodFactorySelector.getFactory(
                AuthMethodType.CLIENT_SECRET_BASIC
        )).thenReturn(factory);

        when(factory.create(request, associationId))
                .thenReturn(configuration);

        when(authMethodPersisterSelector.getPersister(
                AuthMethodType.CLIENT_SECRET_BASIC
        )).thenReturn(persister);

        CreateClientCommand command =
                privateCommand(authenticationMethodId, request);

        Client result = service.execute(command);

        assertSame(savedClient, result);

        ArgumentCaptor<PrivateClientAuthentication> captor =
                ArgumentCaptor.forClass(PrivateClientAuthentication.class);

        verify(privateClientAuthenticationRepositoryPort)
                .save(captor.capture());

        PrivateClientAuthentication unsavedAssociation =
                captor.getValue();

        assertNull(unsavedAssociation.getId());

        assertEquals(
                clientDatabaseId,
                unsavedAssociation.getClientId()
        );

        assertEquals(
                authenticationMethodId,
                unsavedAssociation.getAuthenticationMethodId()
        );

        verify(factory).create(request, associationId);
        verify(persister).save(configuration);
    }


    @Test
    void execute_shouldUsePublicKeyFactory_whenAuthenticationTypeIsPrivateKeyJwt() {

        stubEnabledRealm();
        stubRealmId();
        configurePrivateClient();

        UUID authenticationMethodId = UUID.randomUUID();
        UUID associationId = UUID.randomUUID();

        when(privateClientAuthenticationMethodRepositoryPort
                .findTypeById(authenticationMethodId))
                .thenReturn(Optional.of(AuthMethodType.PRIVATE_KEY_JWT));

        PrivateClientAuthentication savedAssociation =
                PrivateClientAuthentication.reconstitute(
                        associationId,
                        clientDatabaseId,
                        authenticationMethodId,
                        now
                );

        when(privateClientAuthenticationRepositoryPort.save(any()))
                .thenReturn(savedAssociation);

        AuthMethodFactory factory = mock(AuthMethodFactory.class);
        AuthMethodPersister persister = mock(AuthMethodPersister.class);

        ClientAuthenticationRequest request =
                new ClientAuthenticationRequest(
                        "key-1",
                        UUID.randomUUID(),
                        "public-key-pem",
                        null
                );

        ClientAuthenticationMethod configuration =
                mock(ClientAuthenticationMethod.class);

        when(authMethodFactorySelector.getFactory(
                AuthMethodType.PRIVATE_KEY_JWT
        )).thenReturn(factory);

        when(factory.create(request, associationId))
                .thenReturn(configuration);

        when(authMethodPersisterSelector.getPersister(
                AuthMethodType.PRIVATE_KEY_JWT
        )).thenReturn(persister);

        CreateClientCommand command =
                privateCommand(authenticationMethodId, request);

        service.execute(command);

        verify(authMethodFactorySelector)
                .getFactory(AuthMethodType.PRIVATE_KEY_JWT);

        verify(factory).create(request, associationId);

        verify(authMethodPersisterSelector)
                .getPersister(AuthMethodType.PRIVATE_KEY_JWT);

        verify(persister).save(configuration);
    }


    @Test
    void execute_shouldPropagateException_whenFactoryFails() {

        stubEnabledRealm();
        stubRealmId();
        configurePrivateClient();

        UUID authenticationMethodId = UUID.randomUUID();
        UUID associationId = UUID.randomUUID();

        when(privateClientAuthenticationMethodRepositoryPort
                .findTypeById(authenticationMethodId))
                .thenReturn(Optional.of(AuthMethodType.CLIENT_SECRET_BASIC));

        when(privateClientAuthenticationRepositoryPort.save(any()))
                .thenReturn(
                        PrivateClientAuthentication.reconstitute(
                                associationId,
                                clientDatabaseId,
                                authenticationMethodId,
                                now
                        )
                );

        AuthMethodFactory factory = mock(AuthMethodFactory.class);

        ClientAuthenticationRequest request =
                new ClientAuthenticationRequest(
                        null,
                        null,
                        null,
                        "secret"
                );

        RuntimeException failure =
                new IllegalStateException("Factory failure");

        when(authMethodFactorySelector.getFactory(
                AuthMethodType.CLIENT_SECRET_BASIC
        )).thenReturn(factory);

        when(factory.create(request, associationId))
                .thenThrow(failure);

        CreateClientCommand command =
                privateCommand(authenticationMethodId, request);

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> service.execute(command)
        );

        assertSame(failure, thrown);

        verifyNoInteractions(authMethodPersisterSelector);
    }


    @Test
    void execute_shouldPropagateException_whenPersisterFails() {

        stubEnabledRealm();
        stubRealmId();
        configurePrivateClient();

        UUID authenticationMethodId = UUID.randomUUID();
        UUID associationId = UUID.randomUUID();

        when(privateClientAuthenticationMethodRepositoryPort
                .findTypeById(authenticationMethodId))
                .thenReturn(Optional.of(AuthMethodType.CLIENT_SECRET_BASIC));

        when(privateClientAuthenticationRepositoryPort.save(any()))
                .thenReturn(
                        PrivateClientAuthentication.reconstitute(
                                associationId,
                                clientDatabaseId,
                                authenticationMethodId,
                                now
                        )
                );

        AuthMethodFactory factory = mock(AuthMethodFactory.class);
        AuthMethodPersister persister = mock(AuthMethodPersister.class);

        ClientAuthenticationRequest request =
                new ClientAuthenticationRequest(
                        null,
                        null,
                        null,
                        "secret"
                );

        ClientAuthenticationMethod configuration =
                mock(ClientAuthenticationMethod.class);

        RuntimeException failure =
                new IllegalStateException("Persistence failure");

        when(authMethodFactorySelector.getFactory(
                AuthMethodType.CLIENT_SECRET_BASIC
        )).thenReturn(factory);

        when(factory.create(request, associationId))
                .thenReturn(configuration);

        when(authMethodPersisterSelector.getPersister(
                AuthMethodType.CLIENT_SECRET_BASIC
        )).thenReturn(persister);

        doThrow(failure)
                .when(persister)
                .save(configuration);

        CreateClientCommand command =
                privateCommand(authenticationMethodId, request);

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> service.execute(command)
        );

        assertSame(failure, thrown);

        verify(persister).save(configuration);
    }
}