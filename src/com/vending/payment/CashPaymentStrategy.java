package com.vending.payment;

import java.math.BigDecimal;

/**
 * Cash payment strategy implementation
 */
public class CashPaymentStrategy implements PaymentStrategy {
    
    private final BigDecimal amountProvided;
    
    public CashPaymentStrategy(BigDecimal amountProvided) {
        this.amountProvided = amountProvided;
    }
    
    @Override
    public boolean processPayment(BigDecimal amount) {
        // Cash payment is always successful if sufficient amount is provided
        return amountProvided.compareTo(amount) >= 0;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "Cash";
    }
    
    @Override
    public boolean isAvailable() {
        return true; // Cash is always available
    }
    
    @Override
    public BigDecimal getAdditionalFees() {
        return BigDecimal.ZERO; // No additional fees for cash
    }
    
    public BigDecimal getAmountProvided() {
        return amountProvided;
    }
    
    public BigDecimal calculateChange(BigDecimal amount) {
        return amountProvided.subtract(amount);
    }
}
