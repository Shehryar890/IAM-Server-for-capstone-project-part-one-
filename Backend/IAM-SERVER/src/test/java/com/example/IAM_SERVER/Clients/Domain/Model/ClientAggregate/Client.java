package com.example.IAM_SERVER.Clients.Domain.Model.ClientAggregate;

import com.example.IAM_SERVER.Clients.Domain.Exceptions.ClientDomainException;
import com.example.IAM_SERVER.Clients.Domain.Model.Entity.Client;
import com.example.IAM_SERVER.Clients.Domain.Model.Enum.ClientType;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    private final UUID realmId = UUID.randomUUID();



    private final ClientType clientType = ClientType.values()[0];

    private final ClientType anotherClientType =
            ClientType.values().length > 1
                    ? ClientType.values()[1]
                    : clientType;

    private final Instant createdAt = Instant.now();
    private final Instant updatedAt = Instant.now();

    // ==========================================
    // CREATE
    // ==========================================

    @Test
    void shouldCreateClientWhenAllInputsAreValid() {

        Client client = Client.create(
                realmId,
                "client-123",
                "My Application",
                clientType
        );

        assertNull(client.getId());
        assertEquals(realmId, client.getRealmId());
        assertEquals("client-123", client.getClientId());
        assertEquals("My Application", client.getName());
        assertEquals(clientType, client.getClientType());
        assertNull(client.getCreatedAt());
        assertNull(client.getUpdatedAt());
    }

    @Test
    void shouldRejectCreationWhenRealmIdIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        null,
                        "client-123",
                        "My Application",
                        clientType
                )
        );
    }

    @Test
    void shouldRejectCreationWhenClientIdIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        realmId,
                        null,
                        "My Application",
                        clientType
                )
        );
    }

    @Test
    void shouldRejectCreationWhenClientIdIsBlank() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        realmId,
                        "   ",
                        "My Application",
                        clientType
                )
        );
    }

    @Test
    void shouldRejectCreationWhenClientIdExceeds100Characters() {

        String clientId = "a".repeat(101);

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        realmId,
                        clientId,
                        "My Application",
                        clientType
                )
        );
    }

    @Test
    void shouldCreateClientWhenClientIdContainsExactly100Characters() {

        String clientId = "a".repeat(100);

        Client client = Client.create(
                realmId,
                clientId,
                "My Application",
                clientType
        );

        assertEquals(clientId, client.getClientId());
    }

    @Test
    void shouldRejectCreationWhenNameIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        realmId,
                        "client-123",
                        null,
                        clientType
                )
        );
    }

    @Test
    void shouldRejectCreationWhenNameIsBlank() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        realmId,
                        "client-123",
                        "   ",
                        clientType
                )
        );
    }

    @Test
    void shouldRejectCreationWhenNameExceeds150Characters() {

        String name = "a".repeat(151);

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        realmId,
                        "client-123",
                        name,
                        clientType
                )
        );
    }

    @Test
    void shouldCreateClientWhenNameContainsExactly150Characters() {

        String name = "a".repeat(150);

        Client client = Client.create(
                realmId,
                "client-123",
                name,
                clientType
        );

        assertEquals(name, client.getName());
    }

    @Test
    void shouldRejectCreationWhenClientTypeIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.create(
                        realmId,
                        "client-123",
                        "My Application",
                        null
                )
        );
    }

    // ==========================================
    // RECONSTITUTE
    // ==========================================

    @Test
    void shouldReconstituteClientWhenAllInputsAreValid() {

        UUID id = UUID.randomUUID();

        Client client = Client.reconstitute(
                id,
                realmId,
                "client-123",
                "My Application",
                clientType,
                createdAt,
                updatedAt
        );

        assertEquals(id, client.getId());
        assertEquals(realmId, client.getRealmId());
        assertEquals("client-123", client.getClientId());
        assertEquals("My Application", client.getName());
        assertEquals(clientType, client.getClientType());
        assertEquals(createdAt, client.getCreatedAt());
        assertEquals(updatedAt, client.getUpdatedAt());
    }

    @Test
    void shouldRejectReconstitutionWhenIdIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.reconstitute(
                        null,
                        realmId,
                        "client-123",
                        "My Application",
                        clientType,
                        createdAt,
                        updatedAt
                )
        );
    }

    @Test
    void shouldRejectReconstitutionWhenRealmIdIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.reconstitute(
                        UUID.randomUUID(),
                        null,
                        "client-123",
                        "My Application",
                        clientType,
                        createdAt,
                        updatedAt
                )
        );
    }

    @Test
    void shouldRejectReconstitutionWhenCreatedAtIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.reconstitute(
                        UUID.randomUUID(),
                        realmId,
                        "client-123",
                        "My Application",
                        clientType,
                        null,
                        updatedAt
                )
        );
    }

    @Test
    void shouldRejectReconstitutionWhenUpdatedAtIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.reconstitute(
                        UUID.randomUUID(),
                        realmId,
                        "client-123",
                        "My Application",
                        clientType,
                        createdAt,
                        null
                )
        );
    }

    @Test
    void shouldRejectReconstitutionWhenClientIdIsInvalid() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.reconstitute(
                        UUID.randomUUID(),
                        realmId,
                        "",
                        "My Application",
                        clientType,
                        createdAt,
                        updatedAt
                )
        );
    }

    @Test
    void shouldRejectReconstitutionWhenNameIsInvalid() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.reconstitute(
                        UUID.randomUUID(),
                        realmId,
                        "client-123",
                        "",
                        clientType,
                        createdAt,
                        updatedAt
                )
        );
    }

    @Test
    void shouldRejectReconstitutionWhenClientTypeIsNull() {

        assertThrows(
                ClientDomainException.class,
                () -> Client.reconstitute(
                        UUID.randomUUID(),
                        realmId,
                        "client-123",
                        "My Application",
                        null,
                        createdAt,
                        updatedAt
                )
        );
    }

    // ==========================================
    // RENAME
    // ==========================================

    @Test
    void shouldRenameClientWhenNewNameIsValid() {

        Client client = createValidClient();

        client.rename("Updated Application");

        assertEquals("Updated Application", client.getName());
    }

    @Test
    void shouldRejectRenameWhenNewNameIsNull() {

        Client client = createValidClient();

        assertThrows(
                ClientDomainException.class,
                () -> client.rename(null)
        );

        assertEquals("My Application", client.getName());
    }

    @Test
    void shouldRejectRenameWhenNewNameIsBlank() {

        Client client = createValidClient();

        assertThrows(
                ClientDomainException.class,
                () -> client.rename("   ")
        );

        assertEquals("My Application", client.getName());
    }

    @Test
    void shouldRejectRenameWhenNewNameExceeds150Characters() {

        Client client = createValidClient();

        assertThrows(
                ClientDomainException.class,
                () -> client.rename("a".repeat(151))
        );

        assertEquals("My Application", client.getName());
    }

    @Test
    void shouldRenameClientWhenNewNameContainsExactly150Characters() {

        Client client = createValidClient();

        String newName = "a".repeat(150);

        client.rename(newName);

        assertEquals(newName, client.getName());
    }

    // ==========================================
    // CHANGE CLIENT TYPE
    // ==========================================

    @Test
    void shouldChangeClientTypeWhenNewTypeIsValid() {

        Client client = createValidClient();

        client.changeClientType(anotherClientType);

        assertEquals(anotherClientType, client.getClientType());
    }

    @Test
    void shouldRejectClientTypeChangeWhenNewTypeIsNull() {

        Client client = createValidClient();

        assertThrows(
                ClientDomainException.class,
                () -> client.changeClientType(null)
        );

        assertEquals(clientType, client.getClientType());
    }

    @Test
    void shouldPreserveClientTypeWhenSameTypeIsProvided() {

        Client client = createValidClient();

        client.changeClientType(clientType);

        assertEquals(clientType, client.getClientType());
    }

    // ==========================================
    // HELPER
    // ==========================================

    private Client createValidClient() {

        return Client.create(
                realmId,
                "client-123",
                "My Application",
                clientType
        );
    }
}