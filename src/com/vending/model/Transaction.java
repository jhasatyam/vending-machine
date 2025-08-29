package com.vending.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents a transaction in the vending machine
 */
public class Transaction {
    private final String transactionId;
    private final Product product;
    private final int quantity;
    private final BigDecimal totalAmount;
    private final PaymentMethod paymentMethod;
    private final LocalDateTime timestamp;
    private TransactionStatus status;
    private String failureReason;

    public Transaction(Product product, int quantity, BigDecimal totalAmount, PaymentMethod paymentMethod) {
        this.transactionId = UUID.randomUUID().toString();
        this.product = Objects.requireNonNull(product, "Product cannot be null");
        this.quantity = quantity;
        this.totalAmount = Objects.requireNonNull(totalAmount, "Total amount cannot be null");
        this.paymentMethod = Objects.requireNonNull(paymentMethod, "Payment method cannot be null");
        this.timestamp = LocalDateTime.now();
        this.status = TransactionStatus.PENDING;
        
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Total amount must be positive");
        }
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public TransactionStatus getStatus() { return status; }
    public String getFailureReason() { return failureReason; }

    // Business methods
    public void markAsCompleted() {
        this.status = TransactionStatus.COMPLETED;
    }

    public void markAsFailed(String reason) {
        this.status = TransactionStatus.FAILED;
        this.failureReason = reason;
    }

    public void markAsCancelled() {
        this.status = TransactionStatus.CANCELLED;
    }

    public boolean isCompleted() {
        return status == TransactionStatus.COMPLETED;
    }

    public boolean isFailed() {
        return status == TransactionStatus.FAILED;
    }

    public boolean isPending() {
        return status == TransactionStatus.PENDING;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(transactionId, that.transactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", product=" + product.getName() +
                ", quantity=" + quantity +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                '}';
    }
}
