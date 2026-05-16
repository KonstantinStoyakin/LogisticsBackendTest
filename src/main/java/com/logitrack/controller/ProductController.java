package com.logitrack.controller;

import com.logitrack.entity.Product;
import com.logitrack.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductRepository productRepository;
    
    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(productRepository.findAll());
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam(required = false) String q) {
        if (q == null || q.isEmpty()) {
            return ResponseEntity.ok(productRepository.findAll());
        }
        return ResponseEntity.ok(productRepository.search(q));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable String id) {
        return productRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product) {
        product.setId(UUID.randomUUID().toString());
        product.setCreatedAt(java.time.LocalDateTime.now());
        return ResponseEntity.ok(productRepository.save(product));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable String id, @RequestBody Product product) {
        return productRepository.findById(id)
            .map(existingProduct -> {
                if (product.getName() != null) existingProduct.setName(product.getName());
                if (product.getSku() != null) existingProduct.setSku(product.getSku());
                if (product.getUnit() != null) existingProduct.setUnit(product.getUnit());
                if (product.getWeight() != null) existingProduct.setWeight(product.getWeight());
                if (product.getCategory() != null) existingProduct.setCategory(product.getCategory());
                if (product.getDimensions() != null) existingProduct.setDimensions(product.getDimensions());
                return ResponseEntity.ok(productRepository.save(existingProduct));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
