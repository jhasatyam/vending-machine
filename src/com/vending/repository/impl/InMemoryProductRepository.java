package com.vending.repository.impl;

import com.vending.model.Product;
import com.vending.model.ProductCategory;
import com.vending.repository.ProductRepository;
import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory implementation of ProductRepository
 */
public class InMemoryProductRepository implements ProductRepository {
    
    private final Map<String, Product> products = new HashMap<>();
    
    @Override
    public Product save(Product product) {
        products.put(product.getId(), product);
        return product;
    }
    
    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }
    
    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }
    
    @Override
    public List<Product> findByCategory(ProductCategory category) {
        return products.values().stream()
                .filter(product -> product.getCategory() == category)
                .collect(Collectors.toList());
    }
    
    @Override
    public boolean existsById(String id) {
        return products.containsKey(id);
    }
}
