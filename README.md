# Vending Machine System - Low Level Design

## Overview
A highly scalable, SOLID-principle compliant vending machine system designed for Amazon staff candidates. The system demonstrates clean architecture, dependency injection, and separation of concerns.

## Architecture Overview

### 1. **Domain Models** (`src/com/vending/model/`)
- **Product**: Core product entity with validation
- **InventoryItem**: Inventory management with quantity tracking
- **Transaction**: Purchase transaction management
- **Enums**: ProductCategory, PaymentMethod, TransactionStatus

### 2. **Data Transfer Objects** (`src/com/vending/dto/`)
- **ProductDTO**: Product information for client consumption
- **PurchaseRequestDTO**: Purchase request data
- **PurchaseResponseDTO**: Purchase response with status and change

### 3. **Repository Layer** (`src/com/vending/repository/`)
- **Interfaces**: ProductRepository, InventoryRepository, TransactionRepository
- **In-Memory Implementations**: HashMap-based storage for demonstration
- **Future**: Easy to swap with database implementations

### 4. **Service Layer** (`src/com/vending/service/`)
- **VendingMachineService**: Main business logic orchestrator
- **Handles**: Purchase processing, inventory management, product queries

## SOLID Principles Implementation

### 1. **Single Responsibility Principle (SRP)**
- Each class has one clear responsibility
- Product handles product data, InventoryItem handles stock, etc.

### 2. **Open/Closed Principle (OCP)**
- Repository interfaces allow new implementations without changing existing code
- Easy to add new payment methods or product categories

### 3. **Liskov Substitution Principle (LSP)**
- All repository implementations are interchangeable
- In-memory can be replaced with database implementations

### 4. **Interface Segregation Principle (ISP)**
- Repository interfaces are focused and specific
- No client forced to depend on methods it doesn't use

### 5. **Dependency Inversion Principle (DIP)**
- Service depends on repository interfaces, not concrete implementations
- Easy to inject different implementations for testing

## Key Features

### 1. **Purchase Processing**
- Product availability validation
- Payment amount validation
- Inventory updates
- Transaction recording
- Change calculation

### 2. **Inventory Management**
- Real-time stock tracking
- Low stock alerts
- Out-of-stock detection
- Capacity management

### 3. **Payment Support**
- Multiple payment methods (Cash, Credit Card, etc.)
- Amount validation
- Change calculation for cash payments

### 4. **Reporting & Analytics**
- Transaction history
- Revenue tracking
- Product category filtering
- Inventory status monitoring

## Scalability Features

### 1. **Repository Pattern**
- Easy to switch from in-memory to database
- Support for caching layers
- Horizontal scaling capability

### 2. **Service Layer Abstraction**
- Business logic separated from data access
- Easy to add new business rules
- Transaction management ready

### 3. **DTO Pattern**
- Clean data transfer between layers
- API versioning support
- Client-server separation

### 4. **Exception Handling**
- Comprehensive error management
- User-friendly error messages
- Transaction rollback capability

## How to Run

### Prerequisites
- Java 11 or higher
- Maven (optional, for dependency management)

### Compilation
```bash
# Navigate to project directory
cd "Vending Machine"

# Make the script executable (if not already)
chmod +x compile_and_run.sh

# Run the compilation and execution script
./compile_and_run.sh
```

### Manual Compilation (Alternative)
```bash
# Navigate to project directory
cd "Vending Machine"

# Compile all Java files
javac -d . src/com/vending/**/*.java src/Main.java src/TestRunner.java

# Run the demo
java -cp . Main

# Run the test runner
java -cp . TestRunner
```

### Expected Output
The system will demonstrate:
1. **Sample Data Loading**: 5 products with inventory
2. **Successful Purchase**: Cash payment with change calculation
3. **Insufficient Funds**: Payment validation
4. **Out of Stock**: Inventory validation
5. **Credit Card Purchase**: Different payment method
6. **Inventory Updates**: Real-time stock changes
7. **Transaction History**: Complete purchase records
8. **Category Search**: Product filtering by category
9. **Low Stock Alerts**: Inventory monitoring

## Testing Strategy

### 1. **Unit Testing**
- Each repository can be tested independently
- Service layer can be tested with mock repositories
- DTOs can be tested for data integrity

### 2. **Integration Testing**
- Full workflow testing with in-memory repositories
- End-to-end purchase flow validation
- Error scenario testing

### 3. **Mock Testing**
- Easy to mock repository interfaces
- Service layer testing without database dependencies
- Performance testing with large datasets

## Future Enhancements

### 1. **Database Integration**
- PostgreSQL/MySQL repository implementations
- Connection pooling
- Transaction management

### 2. **Caching Layer**
- Redis integration for frequently accessed data
- Product catalog caching
- Inventory status caching

### 3. **API Layer**
- RESTful endpoints
- GraphQL support
- API documentation (Swagger)

### 4. **Monitoring & Logging**
- Application metrics
- Structured logging
- Performance monitoring

### 5. **Security**
- Authentication & authorization
- Payment encryption
- Audit logging

## Code Quality Features

### 1. **Input Validation**
- Null checks with Objects.requireNonNull
- Business rule validation
- Comprehensive error messages

### 2. **Immutable Objects**
- Final fields where possible
- Builder pattern ready
- Thread-safe design

### 3. **Exception Handling**
- Specific exception types
- Graceful degradation
- User-friendly error messages

### 4. **Documentation**
- Comprehensive JavaDoc
- Clear method signatures
- Example usage in Main class

## Design Patterns Used

### 1. **Repository Pattern**
- Data access abstraction
- Easy testing and mocking
- Implementation swapping

### 2. **DTO Pattern**
- Data transfer between layers
- API versioning support
- Clean separation

### 3. **Strategy Pattern**
- Multiple payment methods
- Extensible design
- Easy to add new strategies

### 4. **Factory Pattern**
- Object creation abstraction
- Configuration-based instantiation
- Dependency injection ready

This system demonstrates enterprise-level Java development practices and is ready for production use with minimal modifications.
