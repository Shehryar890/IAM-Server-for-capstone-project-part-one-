
package com.example.IAM_SERVER.Realm.Adapter.out.Jpa.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Table(name = "realm")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RealmEntity {

    @Id
    @Generated
    @ColumnDefault("gen_random_uuid()")
    @Column(name = "realm_id", nullable = false, updatable = false)
    private UUID realmId;

    @Setter
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Setter
    @Column(name = "realm_key", nullable = false, length = 100)
    private String realmKey;

    @Setter
    @Column(name = "description", length = 500)
    private String description;

    @Setter
    @Column(name = "enabled", nullable = false)
    private boolean enabled;

    @Generated
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;


    public static RealmEntity create() {
        return new RealmEntity();
    }
}
