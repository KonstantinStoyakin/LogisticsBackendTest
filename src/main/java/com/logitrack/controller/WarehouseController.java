package com.logitrack.controller;

import com.logitrack.entity.PalletItem;
import com.logitrack.entity.WarehousePallet;
import com.logitrack.repository.WarehousePalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/warehouse/pallets")
@RequiredArgsConstructor
public class WarehouseController {
    
    private final WarehousePalletRepository warehousePalletRepository;
    
    @GetMapping
    public ResponseEntity<List<WarehousePallet>> getAll() {
        return ResponseEntity.ok(warehousePalletRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<WarehousePallet> getById(@PathVariable String id) {
        return ResponseEntity.ok(warehousePalletRepository.findById(id).orElseThrow());
    }
    
    @GetMapping("/by-destination/{locationId}")
    public ResponseEntity<List<WarehousePallet>> getByDestination(@PathVariable String locationId) {
        return ResponseEntity.ok(warehousePalletRepository.findByDestinationLocationId(locationId));
    }
    
    @PostMapping
    public ResponseEntity<WarehousePallet> create(@RequestBody WarehousePallet pallet) {
        pallet.setId(UUID.randomUUID().toString());
        pallet.setNumber("P-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        pallet.setCreatedAt(LocalDateTime.now());
        return ResponseEntity.ok(warehousePalletRepository.save(pallet));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<WarehousePallet> update(@PathVariable String id, @RequestBody WarehousePallet pallet) {
        pallet.setId(id);
        return ResponseEntity.ok(warehousePalletRepository.save(pallet));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        warehousePalletRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/items")
    public ResponseEntity<WarehousePallet> addItem(@PathVariable String id, @RequestBody PalletItem item) {
        WarehousePallet pallet = warehousePalletRepository.findById(id).orElseThrow();
        item.setId(UUID.randomUUID().toString());
        pallet.getItems().add(item);
        pallet.setTotalWeight(pallet.getTotalWeight() + item.getWeight());
        return ResponseEntity.ok(warehousePalletRepository.save(pallet));
    }
    
    @DeleteMapping("/{id}/items/{itemId}")
    public ResponseEntity<WarehousePallet> removeItem(@PathVariable String id, @PathVariable String itemId) {
        WarehousePallet pallet = warehousePalletRepository.findById(id).orElseThrow();
        PalletItem item = pallet.getItems().stream()
            .filter(i -> i.getId().equals(itemId))
            .findFirst()
            .orElseThrow();
        pallet.getItems().remove(item);
        pallet.setTotalWeight(pallet.getTotalWeight() - item.getWeight());
        return ResponseEntity.ok(warehousePalletRepository.save(pallet));
    }
    
    @PostMapping("/{id}/print")
    public ResponseEntity<Void> print(@PathVariable String id) {
        WarehousePallet pallet = warehousePalletRepository.findById(id).orElseThrow();
        pallet.setPrintedAt(LocalDateTime.now());
        warehousePalletRepository.save(pallet);
        return ResponseEntity.ok().build();
    }
}
