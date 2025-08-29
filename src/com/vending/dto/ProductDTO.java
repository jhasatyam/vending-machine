package com.vending.dto;

import com.vending.model.ProductCategory;
import java.math.BigDecimal;

/**
 * Data Transfer Object for Product information
 */
public class ProductDTO {
    private final String id;
    private final String name;
    private final BigDecimal price;
    private final ProductCategory category;
    private final boolean available;
    private final int availableQuantity;

    public ProductDTO(String id, String name, BigDecimal price, 
                     ProductCategory category, boolean available, int availableQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.available = available;
        this.availableQuantity = availableQuantity;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public ProductCategory getCategory() { return category; }
    public boolean isAvailable() { return available; }
    public int getAvailableQuantity() { return availableQuantity; }

    @Override
    public String toString() {
        return "ProductDTO{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category=" + category +
                ", available=" + available +
                ", availableQuantity=" + availableQuantity +
                '}';
    }
}
