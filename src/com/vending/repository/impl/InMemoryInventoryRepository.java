package com.vending.repository.impl;

import com.vending.model.InventoryItem;
import com.vending.repository.InventoryRepository;
import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory implementation of InventoryRepository
 */
public class InMemoryInventoryRepository implements InventoryRepository {
    
    private final Map<String, InventoryItem> inventory = new HashMap<>();
    
    @Override
    public InventoryItem save(InventoryItem inventoryItem) {
        inventory.put(inventoryItem.getProduct().getId(), inventoryItem);
        return inventoryItem;
    }
    
    @Override
    public Optional<InventoryItem> findByProductId(String productId) {
        return Optional.ofNullable(inventory.get(productId));
    }
    
    @Override
    public List<InventoryItem> findAll() {
        return new ArrayList<>(inventory.values());
    }
    
    @Override
    public List<InventoryItem> findLowStockItems() {
        return inventory.values().stream()
                .filter(InventoryItem::isLowStock)
                .collect(Collectors.toList());
    }
    
    @Override
    public boolean addQuantity(String productId, int amount) {
        InventoryItem item = inventory.get(productId);
        if (item != null) {
            try {
                item.addQuantity(amount);
                return true;
            } catch (IllegalArgumentException e) {
                return false;
            }
        }
        return false;
    }
    
    @Override
    public boolean removeQuantity(String productId, int amount) {
        InventoryItem item = inventory.get(productId);
        if (item != null) {
            try {
                item.removeQuantity(amount);
                return true;
            } catch (IllegalArgumentException e) {
                return false;
            }
        }
        return false;
    }
    
    @Override
    public boolean isInStock(String productId) {
        InventoryItem item = inventory.get(productId);
        return item != null && item.isAvailable();
    }
    
    @Override
    public int getAvailableQuantity(String productId) {
        InventoryItem item = inventory.get(productId);
        return item != null ? item.getQuantity() : 0;
    }
}
