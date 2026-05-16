package com.logitrack.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class User {
    
    @Id
    private String id;
    
    @Column(name = "full_name", nullable = false)
    private String fullName;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole role;
    
    @Column(unique = true, nullable = false)
    private String login;
    
    @JsonIgnore
    @Column(nullable = false)
    private String password;
    
    @Column(nullable = false)
    @Builder.Default
    private String status = "offline";
    
    public enum UserRole {
        driver, admin, warehouse
    }
    
    @JsonProperty("id")
    public String getId() {
        return id;
    }
    
    @JsonIgnore
    public String getPassword() {
        return password;
    }
}
