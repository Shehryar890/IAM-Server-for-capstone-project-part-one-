
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities;

import jakarta.persistence.*;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "clientpublickey_authentication",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_cpka_authentication_id",
                        columnNames = "client_authentication_id"
                ),
                @UniqueConstraint(
                        name = "uq_client_public_key_key_id",
                        columnNames = "key_id"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class ClientPublicKeyAuthenticationEntity {

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "client_authentication_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_cpka_authentication_id")
    )
    private PrivateClientAuthenticationEntity clientAuthentication;

    @Column(name = "key_id", nullable = false, length = 100)
    private String keyId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "supported_algorithm_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_cpka_algorithm_id")
    )
    private ClientPublicKeySupportedAlgorithmEntity supportedAlgorithm;

    @Column(name = "public_key", nullable = false, columnDefinition = "TEXT")
    private String publicKey;

    @Generated(event = EventType.INSERT)
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
