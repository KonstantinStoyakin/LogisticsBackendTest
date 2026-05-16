package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trips")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Trip {
    
    @Id
    private String id;
    
    @Column(name = "loading_location_id", nullable = false)
    private String loadingLocationId;
    
    @ElementCollection
    @CollectionTable(name = "trip_destinations", 
        joinColumns = @JoinColumn(name = "trip_id"))
    @Column(name = "destination_location_id")
    @Builder.Default
    private List<String> destinationLocationIds = new ArrayList<>();
    
    @Column(name = "total_distance", nullable = false)
    private Double totalDistance;
    
    @Column(nullable = false)
    private Double fuelPrice;
    
    @Column(nullable = false)
    private Double tollCost;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;
    
    @Column(name = "driver_id", nullable = false)
    private String driverId;
    
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TripStop> stops = new ArrayList<>();
    
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PalletPlace> pallets = new ArrayList<>();
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TripStatus status;
    
    @Column(name = "current_stop_index", nullable = false)
    @Builder.Default
    private Integer currentStopIndex = 0;
    
    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "started_at")
    private LocalDateTime startedAt;
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
    
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "distance", column = @Column(name = "cost_distance")),
        @AttributeOverride(name = "fuelCost", column = @Column(name = "cost_fuel_cost")),
        @AttributeOverride(name = "tollCost", column = @Column(name = "cost_toll_cost")),
        @AttributeOverride(name = "totalCost", column = @Column(name = "cost_total_cost")),
        @AttributeOverride(name = "fuelConsumed", column = @Column(name = "cost_fuel_consumed")),
        @AttributeOverride(name = "fuelPrice", column = @Column(name = "cost_fuel_price"))
    })
    private CostEstimate costEstimate;
    
    public enum TripStatus {
        loading, in_transit, unloading, completed
    }
    
    @Embeddable
    @Getter @Setter
    @NoArgsConstructor @AllArgsConstructor
    @Builder
    public static class CostEstimate {
        private Double distance;
        private Double fuelCost;
        private Double tollCost;
        private Double totalCost;
        private Double fuelConsumed;
        private Double fuelPrice;
    }
}
