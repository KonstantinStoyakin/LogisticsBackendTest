package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pallet_items")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class PalletItem {
    
    @Id
    private String id;
    
    @Column(nullable = false)
    private String productId;
    
    @Column(nullable = false)
    private String productName;
    
    @Column(nullable = false)
    private Integer quantity;
    
    @Column(nullable = false)
    private String unit;
    
    @Column(nullable = false)
    private Double weight;
}
