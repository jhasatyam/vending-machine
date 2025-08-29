package com.vending.service;

import com.vending.model.*;
import com.vending.repository.*;
import com.vending.dto.*;
import com.vending.payment.PaymentStrategy;
import com.vending.payment.PaymentStrategyFactory;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Main service class for vending machine operations
 * Implements the Strategy pattern for payment processing
 * Follows Dependency Inversion Principle through interfaces
 */
public class VendingMachineService implements VendingMachineServiceInterface {
    
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final TransactionRepository transactionRepository;
    
    public VendingMachineService(ProductRepository productRepository, 
                                InventoryRepository inventoryRepository,
                                TransactionRepository transactionRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
        this.transactionRepository = transactionRepository;
    }
    
    @Override
    public PurchaseResponseDTO processPurchase(PurchaseRequestDTO request) {
        try {
            // Validate product exists
            Optional<Product> productOpt = productRepository.findById(request.getProductId());
            if (productOpt.isEmpty()) {
                return new PurchaseResponseDTO("", false, "Product not found", 
                    TransactionStatus.FAILED, BigDecimal.ZERO, "", 0);
            }
            
            Product product = productOpt.get();
            
            // Check inventory availability
            if (!inventoryRepository.isInStock(request.getProductId())) {
                return new PurchaseResponseDTO("", false, "Product out of stock", 
                    TransactionStatus.FAILED, BigDecimal.ZERO, product.getName(), 0);
            }
            
            int availableQuantity = inventoryRepository.getAvailableQuantity(request.getProductId());
            if (availableQuantity < request.getQuantity()) {
                return new PurchaseResponseDTO("", false, 
                    "Insufficient stock. Available: " + availableQuantity, 
                    TransactionStatus.FAILED, BigDecimal.ZERO, product.getName(), 0);
            }
            
            // Calculate total cost
            BigDecimal totalCost = product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()));
            
            // Create payment strategy using factory
            PaymentStrategy paymentStrategy = PaymentStrategyFactory.createPaymentStrategy(request);
            
            // Add any additional fees
            BigDecimal totalWithFees = totalCost.add(paymentStrategy.getAdditionalFees());
            
            // Validate payment
            if (!paymentStrategy.processPayment(totalWithFees)) {
                return new PurchaseResponseDTO("", false, 
                    "Payment failed for " + paymentStrategy.getPaymentMethodName(), 
                    TransactionStatus.FAILED, BigDecimal.ZERO, product.getName(), 0);
            }
            
            // Create transaction
            Transaction transaction = new Transaction(product, request.getQuantity(), 
                totalWithFees, request.getPaymentMethod());
            
            // Save transaction
            transaction = transactionRepository.save(transaction);
            
            // Update inventory
            inventoryRepository.removeQuantity(request.getProductId(), request.getQuantity());
            
            // Mark transaction as completed
            transaction.markAsCompleted();
            transactionRepository.updateStatus(transaction.getTransactionId(), TransactionStatus.COMPLETED);
            
            // Calculate change (only for cash payments)
            BigDecimal change = BigDecimal.ZERO;
            if (request.getPaymentMethod() == PaymentMethod.CASH && request.getAmountProvided() != null) {
                change = request.getAmountProvided().subtract(totalWithFees);
            }
            
            return new PurchaseResponseDTO(transaction.getTransactionId(), true, 
                "Purchase successful using " + paymentStrategy.getPaymentMethodName() + "!", 
                TransactionStatus.COMPLETED, change, product.getName(), request.getQuantity());
                
        } catch (Exception e) {
            return new PurchaseResponseDTO("", false, "Purchase failed: " + e.getMessage(), 
                TransactionStatus.FAILED, BigDecimal.ZERO, "", 0);
        }
    }
    
    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
            .map(this::convertToProductDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<ProductDTO> getProductsByCategory(ProductCategory category) {
        return productRepository.findAll().stream()
            .filter(product -> product.getCategory() == category)
            .map(this::convertToProductDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<InventoryItem> getInventoryStatus() {
        return inventoryRepository.findAll();
    }
    
    @Override
    public List<InventoryItem> getLowStockItems() {
        return inventoryRepository.findLowStockItems();
    }
    
    @Override
    public List<Transaction> getTransactionHistory() {
        return transactionRepository.findAll();
    }
    
    /**
     * Convert Product to ProductDTO
     */
    private ProductDTO convertToProductDTO(Product product) {
        int availableQuantity = inventoryRepository.getAvailableQuantity(product.getId());
        boolean available = inventoryRepository.isInStock(product.getId());
        
        return new ProductDTO(
            product.getId(),
            product.getName(),
            product.getPrice(),
            product.getCategory(),
            available,
            availableQuantity
        );
    }
}
