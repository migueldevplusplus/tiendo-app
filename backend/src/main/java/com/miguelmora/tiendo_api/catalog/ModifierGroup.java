package com.miguelmora.tiendo_api.catalog;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "modifier_groups")
public class ModifierGroup {

    @Id
    @GeneratedValue
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(name = "min_selections", nullable = false)
    private int minSelections;

    /**
     * Null means the customer can pick as many modifiers as they want.
     */
    @Column(name = "max_selections")
    private Integer maxSelections = 1;

    @OneToMany(mappedBy = "modifierGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("name ASC")
    private Set<Modifier> modifiers = new HashSet<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "disabled_at")
    private OffsetDateTime disabledAt;

    public ModifierGroup(UUID tenantId, String name, int minSelections, Integer maxSelections) {
        this.tenantId = tenantId;
        this.name = name;
        this.minSelections = minSelections;
        this.maxSelections = maxSelections;
    }

    public boolean isActive() {
        return disabledAt == null;
    }

    public void enable() {
        disabledAt = null;
    }

    public void disable() {
        if (disabledAt == null) {
            disabledAt = OffsetDateTime.now();
        }
    }

    public void rename(String name) {
        this.name = name;
    }

    public void updateSelectionRules(int minSelections, Integer maxSelections) {
        this.minSelections = minSelections;
        this.maxSelections = maxSelections;
    }

    public void addModifier(Modifier modifier) {
        modifiers.add(modifier);
    }
}
