package com.logitrack.controller;

import com.logitrack.entity.PriceReference;
import com.logitrack.repository.PriceReferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/prices")
@RequiredArgsConstructor
public class PriceController {
    
    private final PriceReferenceRepository priceRepository;
    
    @GetMapping
    public ResponseEntity<List<PriceReference>> getAll() {
        return ResponseEntity.ok(priceRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PriceReference> getById(@PathVariable String id) {
        return ResponseEntity.ok(priceRepository.findById(id).orElseThrow());
    }
    
    @PostMapping
    public ResponseEntity<PriceReference> create(@RequestBody PriceReference price) {
        price.setId(UUID.randomUUID().toString());
        return ResponseEntity.ok(priceRepository.save(price));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PriceReference> update(@PathVariable String id, @RequestBody PriceReference price) {
        price.setId(id);
        return ResponseEntity.ok(priceRepository.save(price));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        priceRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
