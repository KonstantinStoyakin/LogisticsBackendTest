package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "prices")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class PriceReference {
    
    @Id
    private String id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PriceType type;
    
    @Column(name = "price_value", nullable = false)
    private Double priceValue;
    
    @Column(nullable = false)
    private String unit;
    
    private String description;
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        if (updatedAt == null) {
            updatedAt = LocalDateTime.now();
        }
    }
    
    public enum PriceType {
        fuel, toll, other
    }
}
