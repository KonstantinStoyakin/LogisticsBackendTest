package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "warehouse_pallets")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class WarehousePallet {
    
    @Id
    private String id;
    
    @Column(nullable = false)
    private String number;
    
    @Column(nullable = false)
    private String name;
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "warehouse_pallet_id")
    @Builder.Default
    private List<PalletItem> items = new ArrayList<>();
    
    @Column(name = "total_weight", nullable = false)
    @Builder.Default
    private Double totalWeight = 0.0;
    
    @Column(name = "total_volume", nullable = false)
    @Builder.Default
    private Double totalVolume = 0.0;
    
    @Embedded
    private Dimensions dimensions;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;
    
    @Column
    private LocalDate deadline;
    
    @Column(name = "destination_location_id", nullable = false)
    private String destinationLocationId;
    
    @Column(nullable = false)
    @Builder.Default
    private String status = "pending";
    
    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "printed_at")
    private LocalDateTime printedAt;
    
    public enum Priority {
        red, yellow, green
    }
    
    @Embeddable
    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    public static class Dimensions {
        private Double length;
        private Double width;
        private Double height;
    }
}
