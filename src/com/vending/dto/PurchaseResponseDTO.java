package com.vending.dto;

import com.vending.model.TransactionStatus;
import java.math.BigDecimal;

/**
 * Data Transfer Object for purchase responses
 */
public class PurchaseResponseDTO {
    private final String transactionId;
    private final boolean success;
    private final String message;
    private final TransactionStatus status;
    private final BigDecimal changeAmount;
    private final String productName;
    private final int quantity;

    public PurchaseResponseDTO(String transactionId, boolean success, String message, 
                              TransactionStatus status, BigDecimal changeAmount, 
                              String productName, int quantity) {
        this.transactionId = transactionId;
        this.success = success;
        this.message = message;
        this.status = status;
        this.changeAmount = changeAmount;
        this.productName = productName;
        this.quantity = quantity;
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public TransactionStatus getStatus() { return status; }
    public BigDecimal getChangeAmount() { return changeAmount; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return "PurchaseResponseDTO{" +
                "transactionId='" + transactionId + '\'' +
                ", success=" + success +
                ", message='" + message + '\'' +
                ", status=" + status +
                ", changeAmount=" + changeAmount +
                '}';
    }
}
