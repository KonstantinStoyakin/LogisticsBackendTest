package com.logitrack.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cargo_items")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CargoItem {
    
    @Id
    private String id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private Integer quantity;
    
    @Column(nullable = false)
    private String unit;
    
    private Integer piecesPerBox;
}
