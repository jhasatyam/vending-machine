package com.vending.model;

import java.util.Objects;

/**
 * Represents an inventory item with quantity tracking
 */
public class InventoryItem {
    private final Product product;
    private int quantity;
    private final int maxCapacity;

    public InventoryItem(Product product, int quantity, int maxCapacity) {
        this.product = Objects.requireNonNull(product, "Product cannot be null");
        this.maxCapacity = maxCapacity;
        
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Max capacity must be positive");
        }
        if (quantity > maxCapacity) {
            throw new IllegalArgumentException("Quantity cannot exceed max capacity");
        }
        
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public int getMaxCapacity() { return maxCapacity; }
    public boolean isAvailable() { return quantity > 0; }
    public boolean isLowStock() { return quantity <= maxCapacity * 0.2; }

    public void addQuantity(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount to add cannot be negative");
        }
        if (quantity + amount > maxCapacity) {
            throw new IllegalArgumentException("Cannot add quantity beyond max capacity");
        }
        quantity += amount;
    }

    public void removeQuantity(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount to remove cannot be negative");
        }
        if (quantity < amount) {
            throw new IllegalArgumentException("Cannot remove more than available quantity");
        }
        quantity -= amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InventoryItem that = (InventoryItem) o;
        return Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product);
    }

    @Override
    public String toString() {
        return "InventoryItem{" +
                "product=" + product.getName() +
                ", quantity=" + quantity +
                ", maxCapacity=" + maxCapacity +
                '}';
    }
}
