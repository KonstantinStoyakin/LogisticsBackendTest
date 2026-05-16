package com.logitrack.controller;

import com.logitrack.entity.Location;
import com.logitrack.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {
    
    private final LocationRepository locationRepository;
    
    @GetMapping
    public ResponseEntity<List<Location>> getAll() {
        return ResponseEntity.ok(locationRepository.findAll());
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Location>> search(@RequestParam(required = false) String q) {
        if (q == null || q.isEmpty()) {
            return ResponseEntity.ok(locationRepository.findAll());
        }
        return ResponseEntity.ok(locationRepository.search(q));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Location> getById(@PathVariable String id) {
        return locationRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Location> create(@RequestBody Location location) {
        location.setId(UUID.randomUUID().toString());
        location.setCreatedAt(java.time.LocalDateTime.now());
        return ResponseEntity.ok(locationRepository.save(location));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Location> update(@PathVariable String id, @RequestBody Location location) {
        return locationRepository.findById(id)
            .map(existingLocation -> {
                existingLocation.setCity(location.getCity());
                existingLocation.setAddress(location.getAddress());
                return ResponseEntity.ok(locationRepository.save(existingLocation));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (locationRepository.existsById(id)) {
            locationRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
