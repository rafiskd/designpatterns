package com.telstraacademy.entity;

import com.telstraacademy.utils.enums.InventoryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String inventoryName;
    private String inventoryId;
    private String vendor;
    private String serailNumber;
    private String siteAddress;

    @Enumerated(EnumType.STRING)
    private InventoryStatus status; // AVAILABLE, LOCKED, RESERVED

    private String currentBookingId; // if inventory is locked/reserved for booking

    private LocalDateTime lastUpdated;

    @PrePersist
    @PreUpdate
    public void onUpdate() {
        lastUpdated = LocalDateTime.now();
    }
}
