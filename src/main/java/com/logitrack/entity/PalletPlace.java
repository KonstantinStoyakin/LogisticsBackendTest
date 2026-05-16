package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pallet_places")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class PalletPlace {
    
    @Id
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id")
    private Trip trip;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CargoType type;
    
    @Column
    private String name;
    
    @Column(nullable = false)
    private Double weight;
    
    @Embedded
    private Dimensions dimensions;
    
    @Column(nullable = false)
    private Double volume;
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "pallet_place_id")
    @Builder.Default
    private List<CargoItem> items = new ArrayList<>();
    
    @Column(name = "destination_location_id", nullable = false)
    private String destinationLocationId;
    
    @Column(name = "is_loaded", nullable = false)
    @Builder.Default
    private Boolean isLoaded = false;
    
    @Column(name = "is_delivered", nullable = false)
    @Builder.Default
    private Boolean isDelivered = false;
    
    @Column(name = "bale_number")
    private String baleNumber;
    
    @Column(name = "warehouse_pallet_id")
    private String warehousePalletId;
    
    public enum CargoType {
        pallet, box, bale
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
