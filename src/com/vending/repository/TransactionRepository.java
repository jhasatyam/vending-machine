package com.vending.repository;

import com.vending.model.Transaction;
import com.vending.model.TransactionStatus;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Transaction operations
 * Follows Interface Segregation Principle - only includes methods that are actually used
 */
public interface TransactionRepository {
    
    /**
     * Save a transaction
     */
    Transaction save(Transaction transaction);
    
    /**
     * Find transaction by ID
     */
    Optional<Transaction> findById(String transactionId);
    
    /**
     * Find all transactions
     */
    List<Transaction> findAll();
    
    /**
     * Update transaction status
     */
    boolean updateStatus(String transactionId, TransactionStatus status);
}
