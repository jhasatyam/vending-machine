package com.vending.repository;

import com.vending.model.InventoryItem;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Inventory operations
 * Follows Interface Segregation Principle - only includes methods that are actually used
 */
public interface InventoryRepository {
    
    /**
     * Save or update an inventory item
     */
    InventoryItem save(InventoryItem inventoryItem);
    
    /**
     * Find inventory item by product ID
     */
    Optional<InventoryItem> findByProductId(String productId);
    
    /**
     * Find all inventory items
     */
    List<InventoryItem> findAll();
    
    /**
     * Find low stock items
     */
    List<InventoryItem> findLowStockItems();
    
    /**
     * Add quantity to existing inventory
     */
    boolean addQuantity(String productId, int amount);
    
    /**
     * Remove quantity from existing inventory
     */
    boolean removeQuantity(String productId, int amount);
    
    /**
     * Check if product is in stock
     */
    boolean isInStock(String productId);
    
    /**
     * Get available quantity for a product
     */
    int getAvailableQuantity(String productId);
}
