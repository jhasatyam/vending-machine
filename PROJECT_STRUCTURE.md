# Vending Machine System - Project Structure

## Directory Layout
```
Vending Machine/
├── README.md                           # Comprehensive system documentation
├── PROJECT_STRUCTURE.md               # This file - project organization
├── compile_and_run.sh                 # Compilation and execution script
├── src/
│   ├── Main.java                      # Main demo application
│   ├── TestRunner.java                # Simple test runner
│   └── com/vending/
│       ├── model/                     # Domain models
│       │   ├── Product.java           # Product entity
│       │   ├── ProductCategory.java   # Product categories enum
│       │   ├── InventoryItem.java     # Inventory management
│       │   ├── PaymentMethod.java     # Payment methods enum
│       │   ├── Transaction.java       # Transaction entity
│       │   └── TransactionStatus.java # Transaction status enum
│       ├── dto/                       # Data Transfer Objects
│       │   ├── ProductDTO.java        # Product data transfer
│       │   ├── PurchaseRequestDTO.java # Purchase request data
│       │   └── PurchaseResponseDTO.java # Purchase response data
│       ├── repository/                 # Repository interfaces
│       │   ├── ProductRepository.java  # Product data access
│       │   ├── InventoryRepository.java # Inventory data access
│       │   └── TransactionRepository.java # Transaction data access
│       ├── repository/impl/            # Repository implementations
│       │   ├── InMemoryProductRepository.java    # In-memory product storage
│       │   ├── InMemoryInventoryRepository.java  # In-memory inventory storage
│       │   └── InMemoryTransactionRepository.java # In-memory transaction storage
│       └── service/                    # Business logic services
│           └── VendingMachineService.java # Main business logic orchestrator
```

## Key Components

### 1. **Domain Models** (`model/`)
Core business entities that represent the vending machine domain:
- **Product**: Represents items for sale
- **InventoryItem**: Manages stock levels and capacity
- **Transaction**: Records purchase transactions
- **Enums**: Define valid values for categories, payment methods, and statuses

### 2. **Data Transfer Objects** (`dto/`)
Objects used for data transfer between layers:
- **ProductDTO**: Product information for client consumption
- **PurchaseRequestDTO**: Purchase request data from clients
- **PurchaseResponseDTO**: Purchase result and status information

### 3. **Repository Layer** (`repository/`)
Data access abstraction layer:
- **Interfaces**: Define contracts for data operations
- **In-Memory Implementations**: HashMap-based storage for demonstration
- **Future Ready**: Easy to swap with database implementations

### 4. **Service Layer** (`service/`)
Business logic orchestration:
- **VendingMachineService**: Coordinates all vending operations
- **Purchase Processing**: Handles complete purchase workflows
- **Inventory Management**: Manages stock levels and alerts
- **Business Rules**: Enforces business logic and validation

## Design Patterns Used

### 1. **Repository Pattern**
- Abstracts data access from business logic
- Enables easy testing with mock implementations
- Supports multiple storage backends

### 2. **DTO Pattern**
- Separates internal models from external interfaces
- Enables API versioning and evolution
- Provides clean data contracts

### 3. **Service Layer Pattern**
- Centralizes business logic
- Provides transaction boundaries
- Enables business rule enforcement

### 4. **Dependency Injection**
- Services depend on repository interfaces
- Easy to inject different implementations
- Supports testing and configuration

## SOLID Principles Implementation

### 1. **Single Responsibility Principle (SRP)**
Each class has one clear responsibility:
- `Product` manages product data
- `InventoryItem` manages stock levels
- `VendingMachineService` orchestrates operations

### 2. **Open/Closed Principle (OCP)**
System is open for extension, closed for modification:
- New payment methods can be added
- New product categories can be added
- Repository implementations can be swapped

### 3. **Liskov Substitution Principle (LSP)**
Implementations are interchangeable:
- In-memory repositories can be replaced with database ones
- All implementations follow the same contract

### 4. **Interface Segregation Principle (ISP)**
Interfaces are focused and specific:
- `ProductRepository` only handles product operations
- `InventoryRepository` only handles inventory operations
- No client is forced to depend on unused methods

### 5. **Dependency Inversion Principle (DIP)**
High-level modules don't depend on low-level modules:
- Service depends on repository interfaces
- Business logic doesn't depend on storage implementation

## Scalability Features

### 1. **Horizontal Scaling**
- Repository pattern supports distributed storage
- Service layer can be deployed across multiple instances
- Stateless design enables load balancing

### 2. **Vertical Scaling**
- In-memory implementations can be replaced with database ones
- Caching layers can be added
- Connection pooling for database operations

### 3. **Performance Optimization**
- Lazy loading capabilities
- Pagination support in repositories
- Efficient data structures (HashMap for in-memory)

## Testing Strategy

### 1. **Unit Testing**
- Each component can be tested independently
- Repository interfaces enable easy mocking
- Service layer can be tested with mock repositories

### 2. **Integration Testing**
- Full workflow testing with in-memory repositories
- End-to-end purchase flow validation
- Error scenario testing

### 3. **Performance Testing**
- In-memory implementations enable fast testing
- Large dataset testing capabilities
- Mock repositories for isolated testing

## Future Enhancements

### 1. **Database Integration**
- PostgreSQL/MySQL repository implementations
- Connection pooling and transaction management
- Data migration and versioning

### 2. **Caching Layer**
- Redis integration for frequently accessed data
- Product catalog caching
- Inventory status caching

### 3. **API Layer**
- RESTful endpoints
- GraphQL support
- API documentation and versioning

### 4. **Monitoring & Observability**
- Application metrics
- Structured logging
- Performance monitoring and alerting

This architecture provides a solid foundation for a production-ready vending machine system that can scale from a simple demonstration to a full enterprise application.
