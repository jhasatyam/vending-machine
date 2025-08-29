package com.vending.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Product entity representing items available in the vending machine
 */
public class Product {
    private final String id;
    private final String name;
    private final String description;
    private final BigDecimal price;
    private final ProductCategory category;
    private final int weightInGrams;

    public Product(String id, String name, String description, BigDecimal price, 
                   ProductCategory category, int weightInGrams) {
        this.id = Objects.requireNonNull(id, "Product ID cannot be null");
        this.name = Objects.requireNonNull(name, "Product name cannot be null");
        this.description = description;
        this.price = Objects.requireNonNull(price, "Product price cannot be null");
        this.category = Objects.requireNonNull(category, "Product category cannot be null");
        
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Product price must be positive");
        }
        if (weightInGrams <= 0) {
            throw new IllegalArgumentException("Product weight must be positive");
        }
        
        this.weightInGrams = weightInGrams;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public ProductCategory getCategory() { return category; }
    public int getWeightInGrams() { return weightInGrams; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category=" + category +
                '}';
    }
}
