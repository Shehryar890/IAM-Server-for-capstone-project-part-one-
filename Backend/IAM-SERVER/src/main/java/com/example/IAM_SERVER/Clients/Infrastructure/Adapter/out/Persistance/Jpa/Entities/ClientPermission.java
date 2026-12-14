
package com.example.IAM_SERVER.Clients.Infrastructure.Adapter.out.Persistance.Jpa.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Generated;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "client_permission",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_client_permission",
                        columnNames = {"client_id", "permission_id"}
                )
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ClientPermission {

    @Id
    @Generated
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "client_id", nullable = false, updatable = false)
    private UUID clientId;

    @Column(name = "permission_id", nullable = false, updatable = false)
    private Long permissionId;

    @Generated
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public ClientPermission(UUID clientId, Long permissionId) {
        this.clientId = clientId;
        this.permissionId = permissionId;
    }
}
