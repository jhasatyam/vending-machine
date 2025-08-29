package com.vending.repository;

import com.vending.model.Product;
import com.vending.model.ProductCategory;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Product operations
 */
public interface ProductRepository {
    
    /**
     * Save or update a product
     */
    Product save(Product product);
    
    /**
     * Find product by ID
     */
    Optional<Product> findById(String id);
    
    /**
     * Find all products
     */
    List<Product> findAll();
    
    /**
     * Find products by category
     */
    List<Product> findByCategory(ProductCategory category);
    
    /**
     * Check if product exists by ID
     */
    boolean existsById(String id);
}
