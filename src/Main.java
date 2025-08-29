import com.vending.model.*;
import com.vending.repository.*;
import com.vending.repository.impl.*;
import com.vending.service.VendingMachineService;
import com.vending.dto.*;
import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Vending Machine System Demo ===\n");
        
        // Initialize repositories
        ProductRepository productRepository = new InMemoryProductRepository();
        InventoryRepository inventoryRepository = new InMemoryInventoryRepository();
        TransactionRepository transactionRepository = new InMemoryTransactionRepository();
        
        // Initialize service
        VendingMachineService vendingService = new VendingMachineService(
            productRepository, inventoryRepository, transactionRepository);
        
        // Setup sample data
        setupSampleData(productRepository, inventoryRepository);
        
        // Display available products
        System.out.println("Available Products:");
        displayProducts(vendingService.getAllProducts());
        System.out.println();
        
        // Demo 1: Successful purchase with cash
        System.out.println("=== Demo 1: Successful Cash Purchase ===");
        PurchaseRequestDTO cashRequest = new PurchaseRequestDTO(
            "P001", 2, PaymentMethod.CASH, new BigDecimal("3.00"));
        PurchaseResponseDTO cashResponse = vendingService.processPurchase(cashRequest);
        System.out.println("Purchase Result: " + cashResponse.getMessage());
        System.out.println("Transaction ID: " + cashResponse.getTransactionId());
        System.out.println("Change Amount: $" + cashResponse.getChangeAmount());
        System.out.println();
        
        // Demo 2: Purchase with insufficient funds
        System.out.println("=== Demo 2: Insufficient Funds ===");
        PurchaseRequestDTO insufficientRequest = new PurchaseRequestDTO(
            "P002", 1, PaymentMethod.CASH, new BigDecimal("0.50"));
        PurchaseResponseDTO insufficientResponse = vendingService.processPurchase(insufficientRequest);
        System.out.println("Purchase Result: " + insufficientResponse.getMessage());
        System.out.println();
        
        // Demo 3: Purchase out of stock item
        System.out.println("=== Demo 3: Out of Stock Purchase ===");
        PurchaseRequestDTO outOfStockRequest = new PurchaseRequestDTO(
            "P003", 1, PaymentMethod.CREDIT_CARD, "1234-5678-9012-3456");
        PurchaseResponseDTO outOfStockResponse = vendingService.processPurchase(outOfStockRequest);
        System.out.println("Purchase Result: " + outOfStockResponse.getMessage());
        System.out.println();
        
        // Demo 4: Credit card purchase
        System.out.println("=== Demo 4: Credit Card Purchase ===");
        PurchaseRequestDTO cardRequest = new PurchaseRequestDTO(
            "P004", 1, PaymentMethod.CREDIT_CARD, "9876-5432-1098-7654");
        PurchaseResponseDTO cardResponse = vendingService.processPurchase(cardRequest);
        System.out.println("Purchase Result: " + cardResponse.getMessage());
        System.out.println("Transaction ID: " + cardResponse.getTransactionId());
        System.out.println();
        
        // Demo 5: Debit card purchase
        System.out.println("=== Demo 5: Debit Card Purchase ===");
        PurchaseRequestDTO debitRequest = new PurchaseRequestDTO(
            "P005", 1, PaymentMethod.DEBIT_CARD, "1111-2222-3333-4444");
        PurchaseResponseDTO debitResponse = vendingService.processPurchase(debitRequest);
        System.out.println("Purchase Result: " + debitResponse.getMessage());
        System.out.println("Transaction ID: " + debitResponse.getTransactionId());
        System.out.println();
        
        // Display updated inventory
        System.out.println("Updated Inventory Status:");
        displayInventory(vendingService.getInventoryStatus());
        System.out.println();
        
        // Display transaction history
        System.out.println("Transaction History:");
        displayTransactions(vendingService.getTransactionHistory());
        System.out.println();
        
        // Demo 6: Search products by category
        System.out.println("=== Demo 6: Search by Category ===");
        List<ProductDTO> beverages = vendingService.getProductsByCategory(ProductCategory.BEVERAGES);
        System.out.println("Beverages available: " + beverages.size());
        beverages.forEach(p -> System.out.println("- " + p.getName() + " ($" + p.getPrice() + ")"));
        System.out.println();
        
        // Demo 7: Low stock alert
        System.out.println("=== Demo 7: Low Stock Alert ===");
        List<InventoryItem> lowStockItems = vendingService.getLowStockItems();
        if (!lowStockItems.isEmpty()) {
            System.out.println("Low stock items:");
            lowStockItems.forEach(item -> 
                System.out.println("- " + item.getProduct().getName() + ": " + item.getQuantity() + " remaining"));
        } else {
            System.out.println("All items have sufficient stock.");
        }
        System.out.println();
        
        System.out.println("=== Demo Complete ===");
    }
    
    private static void setupSampleData(ProductRepository productRepo, InventoryRepository inventoryRepo) {
        // Create sample products
        Product coke = new Product("P001", "Coca Cola", "Refreshing carbonated drink", 
                                 new BigDecimal("1.25"), ProductCategory.BEVERAGES, 330);
        Product chips = new Product("P002", "Potato Chips", "Crispy potato chips", 
                                  new BigDecimal("1.50"), ProductCategory.SNACKS, 100);
        Product candy = new Product("P003", "Chocolate Bar", "Delicious chocolate", 
                                  new BigDecimal("0.75"), ProductCategory.CANDIES, 50);
        Product water = new Product("P004", "Mineral Water", "Pure mineral water", 
                                  new BigDecimal("1.75"), ProductCategory.BEVERAGES, 500);
        Product nuts = new Product("P005", "Mixed Nuts", "Healthy mixed nuts", 
                                 new BigDecimal("2.00"), ProductCategory.HEALTHY_FOODS, 150);
        
        // Save products
        productRepo.save(coke);
        productRepo.save(chips);
        productRepo.save(candy);
        productRepo.save(water);
        productRepo.save(nuts);
        
        // Create inventory items
        InventoryItem cokeInventory = new InventoryItem(coke, 10, 20);
        InventoryItem chipsInventory = new InventoryItem(chips, 15, 25);
        InventoryItem candyInventory = new InventoryItem(candy, 0, 30); // Out of stock
        InventoryItem waterInventory = new InventoryItem(water, 8, 15);
        InventoryItem nutsInventory = new InventoryItem(nuts, 3, 10); // Low stock
        
        // Save inventory
        inventoryRepo.save(cokeInventory);
        inventoryRepo.save(chipsInventory);
        inventoryRepo.save(candyInventory);
        inventoryRepo.save(waterInventory);
        inventoryRepo.save(nutsInventory);
        
        System.out.println("Sample data loaded successfully!");
    }
    
    private static void displayProducts(List<ProductDTO> products) {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        
        System.out.printf("%-8s %-20s %-15s %-10s %-10s%n", 
                         "ID", "Name", "Category", "Price", "Stock");
        System.out.println("-".repeat(70));
        
        for (ProductDTO product : products) {
            System.out.printf("%-8s %-20s %-15s $%-9s %-10s%n",
                product.getId(),
                product.getName(),
                product.getCategory().getDisplayName(),
                product.getPrice(),
                product.isAvailable() ? product.getAvailableQuantity() : "Out of Stock");
        }
    }
    
    private static void displayInventory(List<InventoryItem> inventory) {
        if (inventory.isEmpty()) {
            System.out.println("No inventory items.");
            return;
        }
        
        System.out.printf("%-8s %-20s %-10s %-10s %-10s%n", 
                         "ID", "Product", "Quantity", "Max", "Status");
        System.out.println("-".repeat(65));
        
        for (InventoryItem item : inventory) {
            String status = item.isAvailable() ? 
                (item.isLowStock() ? "Low Stock" : "Available") : "Out of Stock";
            
            System.out.printf("%-8s %-20s %-10s %-10s %-10s%n",
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getQuantity(),
                item.getMaxCapacity(),
                status);
        }
    }
    
    private static void displayTransactions(List<Transaction> transactions) {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        System.out.printf("%-15s %-20s %-10s %-10s %-10s%n", 
                         "Transaction ID", "Product", "Quantity", "Amount", "Status");
        System.out.println("-".repeat(75));
        
        for (Transaction transaction : transactions) {
            System.out.printf("%-15s %-20s %-10s $%-9s %-10s%n",
                transaction.getTransactionId().substring(0, 8) + "...",
                transaction.getProduct().getName(),
                transaction.getQuantity(),
                transaction.getTotalAmount(),
                transaction.getStatus().getDisplayName());
        }
    }
}