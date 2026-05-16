package com.logitrack.controller;

import com.logitrack.entity.Vehicle;
import com.logitrack.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    
    private final VehicleRepository vehicleRepository;
    
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAll() {
        return ResponseEntity.ok(vehicleRepository.findAll());
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<Vehicle>> getAvailable() {
        return ResponseEntity.ok(vehicleRepository.findByStatus("free"));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getById(@PathVariable String id) {
        return ResponseEntity.ok(vehicleRepository.findById(id).orElseThrow());
    }
    
    @PostMapping
    public ResponseEntity<Vehicle> create(@RequestBody Vehicle vehicle) {
        vehicle.setId(UUID.randomUUID().toString());
        return ResponseEntity.ok(vehicleRepository.save(vehicle));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> update(@PathVariable String id, @RequestBody Vehicle vehicle) {
        vehicle.setId(id);
        return ResponseEntity.ok(vehicleRepository.save(vehicle));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        vehicleRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
