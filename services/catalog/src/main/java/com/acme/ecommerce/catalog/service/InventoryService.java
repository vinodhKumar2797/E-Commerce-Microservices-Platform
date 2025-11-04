package com.acme.ecommerce.catalog.service;

import com.acme.ecommerce.catalog.domain.Inventory;
import com.acme.ecommerce.catalog.repo.InventoryRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Optional<Inventory> findBySku(String sku) {
        return inventoryRepository.findBySku(sku);
    }
}


