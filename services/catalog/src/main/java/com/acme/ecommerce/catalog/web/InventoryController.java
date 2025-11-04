package com.acme.ecommerce.catalog.web;

import com.acme.ecommerce.catalog.repo.InventoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    private final InventoryRepository inventoryRepository;

    public InventoryController(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @GetMapping("/{sku}")
    public ResponseEntity<Map<String, Object>> get(@PathVariable String sku) {
        return inventoryRepository.findBySku(sku)
                .map(inv -> ResponseEntity.ok(Map.of("sku", inv.getSku(), "available", inv.getAvailable())))
                .orElse(ResponseEntity.notFound().build());
    }
}


