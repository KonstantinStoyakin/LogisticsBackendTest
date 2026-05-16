package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Vehicle {
    
    @Id
    private String id;
    
    @Column(nullable = false)
    private String brand;
    
    @Column(nullable = false)
    private String model;
    
    @Column(name = "license_plate", unique = true, nullable = false)
    private String licensePlate;
    
    @Column(name = "max_weight", nullable = false)
    private Integer maxWeight;
    
    @Column(name = "max_volume", nullable = false)
    private Double maxVolume;
    
    @Column(name = "fuel_consumption", nullable = false)
    private Double fuelConsumption;
    
    @Column(nullable = false)
    @Builder.Default
    private String status = "free";
    
    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
