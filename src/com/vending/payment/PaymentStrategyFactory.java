package com.vending.payment;

import com.vending.model.PaymentMethod;
import com.vending.dto.PurchaseRequestDTO;
import java.math.BigDecimal;

/**
 * Factory for creating payment strategies
 * This follows the Factory pattern for object creation
 */
public class PaymentStrategyFactory {
    
    /**
     * Create a payment strategy based on the purchase request
     */
    public static PaymentStrategy createPaymentStrategy(PurchaseRequestDTO request) {
        switch (request.getPaymentMethod()) {
            case CASH:
                if (request.getAmountProvided() != null) {
                    return new CashPaymentStrategy(request.getAmountProvided());
                }
                throw new IllegalArgumentException("Cash payment requires amount provided");
                
            case CREDIT_CARD:
            case DEBIT_CARD:
                if (request.getAdditionalPaymentInfo() != null) {
                    return new CardPaymentStrategy(request.getPaymentMethod().getDisplayName(), request.getAdditionalPaymentInfo());
                }
                throw new IllegalArgumentException("Card payment requires card number");
                
            case MOBILE_PAYMENT:
                // Future implementation
                throw new UnsupportedOperationException("Mobile payment not yet implemented");
                
            case CONTACTLESS:
                // Future implementation
                throw new UnsupportedOperationException("Contactless payment not yet implemented");
                
            default:
                throw new IllegalArgumentException("Unknown payment method: " + request.getPaymentMethod());
        }
    }
}
