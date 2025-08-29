package com.vending.service;

import com.vending.dto.PurchaseRequestDTO;
import com.vending.dto.PurchaseResponseDTO;
import com.vending.dto.ProductDTO;
import com.vending.model.InventoryItem;
import com.vending.model.ProductCategory;
import com.vending.model.Transaction;
import java.util.List;

/**
 * Service interface for vending machine operations
 * This follows the Interface Segregation Principle
 */
public interface VendingMachineServiceInterface {
    
    /**
     * Process a purchase request
     */
    PurchaseResponseDTO processPurchase(PurchaseRequestDTO request);
    
    /**
     * Get all products with inventory information
     */
    List<ProductDTO> getAllProducts();
    
    /**
     * Get products by category
     */
    List<ProductDTO> getProductsByCategory(ProductCategory category);
    
    /**
     * Get inventory status
     */
    List<InventoryItem> getInventoryStatus();
    
    /**
     * Get low stock items
     */
    List<InventoryItem> getLowStockItems();
    
    /**
     * Get transaction history
     */
    List<Transaction> getTransactionHistory();
}
