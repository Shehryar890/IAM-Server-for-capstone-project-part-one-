package com.example.IAM_SERVER.client.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import org.hibernate.annotations.ColumnDefault;

import java.time.OffsetDateTime;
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
public class ClientPermission {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    @ColumnDefault("gen_random_uuid()")
    private UUID id;

    @Column(name = "client_id", nullable = false)
    private UUID clientId;

    @Column(name = "permission_id", nullable = false)
    private Long permissionId;

    @Column(name = "created_at", nullable = false, updatable = false)
    @ColumnDefault("CURRENT_TIMESTAMP")
    private OffsetDateTime createdAt;

    protected ClientPermission() {
        // Required by JPA
    }

    public ClientPermission(UUID clientId, Long permissionId) {
        this.clientId = clientId;
        this.permissionId = permissionId;
    }

    public UUID getId() {
        return id;
    }

    public UUID getClientId() {
        return clientId;
    }

    public Long getPermissionId() {
        return permissionId;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}