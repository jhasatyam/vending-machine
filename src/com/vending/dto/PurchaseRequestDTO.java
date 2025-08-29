package com.vending.dto;

import com.vending.model.PaymentMethod;
import java.math.BigDecimal;

/**
 * Data Transfer Object for purchase requests
 * Supports different payment methods with flexible parameters
 */
public class PurchaseRequestDTO {
    private final String productId;
    private final int quantity;
    private final PaymentMethod paymentMethod;
    private final BigDecimal amountProvided; // Only used for cash payments
    private final String additionalPaymentInfo; // For card numbers, etc.

    public PurchaseRequestDTO(String productId, int quantity, PaymentMethod paymentMethod, BigDecimal amountProvided) {
        this.productId = productId;
        this.quantity = quantity;
        this.paymentMethod = paymentMethod;
        this.amountProvided = amountProvided;
        this.additionalPaymentInfo = null;
    }
    
    public PurchaseRequestDTO(String productId, int quantity, PaymentMethod paymentMethod, String additionalPaymentInfo) {
        this.productId = productId;
        this.quantity = quantity;
        this.paymentMethod = paymentMethod;
        this.amountProvided = null;
        this.additionalPaymentInfo = additionalPaymentInfo;
    }

    // Getters
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public BigDecimal getAmountProvided() { return amountProvided; }
    public String getAdditionalPaymentInfo() { return additionalPaymentInfo; }

    @Override
    public String toString() {
        return "PurchaseRequestDTO{" +
                "productId='" + productId + '\'' +
                ", quantity=" + quantity +
                ", paymentMethod=" + paymentMethod +
                ", amountProvided=" + amountProvided +
                ", additionalPaymentInfo='" + additionalPaymentInfo + '\'' +
                '}';
    }
}
