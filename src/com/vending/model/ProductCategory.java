package com.vending.model;

/**
 * Enum representing different categories of products in the vending machine
 */
public enum ProductCategory {
    BEVERAGES("Beverages"),
    SNACKS("Snacks"),
    CANDIES("Candies"),
    HEALTHY_FOODS("Healthy Foods"),
    PERSONAL_CARE("Personal Care"),
    ELECTRONICS("Electronics");

    private final String displayName;

    ProductCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
