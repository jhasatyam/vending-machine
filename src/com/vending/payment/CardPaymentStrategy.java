package com.vending.payment;

import java.math.BigDecimal;

/**
 * Card payment strategy implementation
 */
public class CardPaymentStrategy implements PaymentStrategy {
    
    private final String cardType;
    private final String cardNumber;
    private final BigDecimal transactionFee;
    
    public CardPaymentStrategy(String cardType, String cardNumber) {
        this.cardType = cardType;
        this.cardNumber = cardNumber;
        this.transactionFee = new BigDecimal("0.15"); // 15 cents transaction fee
    }
    
    @Override
    public boolean processPayment(BigDecimal amount) {
        // Simulate card payment processing
        // In real implementation, this would call payment gateway
        try {
            // Simulate network delay
            Thread.sleep(100);
            // Simulate 95% success rate
            return Math.random() > 0.05;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
    
    @Override
    public String getPaymentMethodName() {
        return cardType + " Card";
    }
    
    @Override
    public boolean isAvailable() {
        return true; // Card payment is always available
    }
    
    @Override
    public BigDecimal getAdditionalFees() {
        return transactionFee;
    }
    
    public String getCardType() {
        return cardType;
    }
    
    public String getCardNumber() {
        return cardNumber.substring(Math.max(0, cardNumber.length() - 4)); // Last 4 digits only
    }
}
