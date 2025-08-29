package com.vending.payment;

import java.math.BigDecimal;

/**
 * Strategy interface for different payment methods
 * This follows the Strategy pattern for loose coupling
 */
public interface PaymentStrategy {
    
    /**
     * Process payment and return success status
     */
    boolean processPayment(BigDecimal amount);
    
    /**
     * Get the payment method name
     */
    String getPaymentMethodName();
    
    /**
     * Check if this payment method is available
     */
    boolean isAvailable();
    
    /**
     * Get any additional fees for this payment method
     */
    BigDecimal getAdditionalFees();
}
