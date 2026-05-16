package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trip_stops")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class TripStop {
    
    @Id
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id")
    private Trip trip;
    
    @Column(name = "location_id", nullable = false)
    private String locationId;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StopStatus status = StopStatus.pending;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "stop_pallets_to_deliver", 
        joinColumns = @JoinColumn(name = "trip_stop_id")
    )
    @Column(name = "pallets_to_deliver")
    @Builder.Default
    private List<String> palletsToDeliver = new ArrayList<>();
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "stop_pallets_delivered", 
        joinColumns = @JoinColumn(name = "trip_stop_id")
    )
    @Column(name = "pallets_delivered")
    @Builder.Default
    private List<String> palletsDelivered = new ArrayList<>();
    
    @Column(name = "arrived_at")
    private LocalDateTime arrivedAt;
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
    
    public enum StopStatus {
        pending, arrived, completed
    }
}
