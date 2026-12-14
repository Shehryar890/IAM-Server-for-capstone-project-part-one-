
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
        name = "secrettokenauthmethod",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_sta_client_authentication_id",
                        columnNames = "client_authentication_id"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class SecretTokenAuthMethodEntity {

    @Id
    @Generated(event = EventType.INSERT)
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "client_authentication_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_sta_client_authentication_id"
            )
    )
    private PrivateClientAuthenticationEntity clientAuthentication;

    @Column(name = "secret_hash", nullable = false, length = 255)
    private String secretHash;

    @Generated(event = EventType.INSERT)
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
