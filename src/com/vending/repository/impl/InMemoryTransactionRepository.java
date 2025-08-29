package com.vending.repository.impl;

import com.vending.model.Transaction;
import com.vending.model.TransactionStatus;
import com.vending.repository.TransactionRepository;
import java.util.*;
import java.util.stream.Collectors;

/**
 * In-memory implementation of TransactionRepository
 */
public class InMemoryTransactionRepository implements TransactionRepository {
    
    private final Map<String, Transaction> transactions = new HashMap<>();
    
    @Override
    public Transaction save(Transaction transaction) {
        transactions.put(transaction.getTransactionId(), transaction);
        return transaction;
    }
    
    @Override
    public Optional<Transaction> findById(String transactionId) {
        return Optional.ofNullable(transactions.get(transactionId));
    }
    
    @Override
    public List<Transaction> findAll() {
        return new ArrayList<>(transactions.values());
    }
    
    @Override
    public boolean updateStatus(String transactionId, TransactionStatus status) {
        Transaction transaction = transactions.get(transactionId);
        if (transaction != null) {
            switch (status) {
                case COMPLETED:
                    transaction.markAsCompleted();
                    break;
                case FAILED:
                    transaction.markAsFailed("Status updated to failed");
                    break;
                case CANCELLED:
                    transaction.markAsCancelled();
                    break;
                default:
                    return false;
            }
            return true;
        }
        return false;
    }
}
