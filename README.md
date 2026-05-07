<<<<<<< HEAD
# Refactoring Examples

This project contains 8 practical examples of refactoring techniques in Java, demonstrating how to improve code quality while maintaining functionality.

## Project Structure

```
refactoring-examples/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── refactoring/
│                   ├── Main.java
│                   ├── Order.java
│                   ├── Customer.java
│                   ├── Item.java
│                   ├── Payment.java
│                   ├── OrderProcessor.java
│                   ├── Employee.java
│                   ├── DiscountCalculator.java
│                   ├── PaymentProcessor.java
│                   ├── OrderValidator.java
│                   ├── Dog.java
│                   ├── OrderCalculator.java
│                   ├── CompositionExample.java
└── README.md
```

## Refactoring Techniques Demonstrated

### 1. Extract Method Refactoring
**File:** `OrderProcessor.java`

Breaking down long methods into smaller, reusable ones to improve readability and maintainability.

**Before:** Single method handling order processing, discount calculation, and printing.
**After:** Separated into `calculateTotalPrice()`, `applyDiscount()`, `printSummary()`, and `printItems()`.

### 2. Replace Nested Conditional with Polymorphism
**File:** `Employee.java`

Using polymorphism instead of type-based conditionals to follow the Open/Closed Principle.

**Before:** Conditional logic checking employee type strings.
**After:** Abstract `Employee` class with concrete subclasses (`Manager`, `Developer`, `Intern`).

### 3. Simplify Conditionals using Guard Clauses
**File:** `DiscountCalculator.java`

Using early returns to handle exceptional cases and reduce nesting.

**Before:** Nested if-else structure.
**After:** Linear flow with guard clauses for early returns.

### 4. Simplify Conditionals using Strategy Pattern
**File:** `PaymentProcessor.java`

Encapsulating algorithms into separate, interchangeable classes.

**Before:** Conditional logic based on payment method strings.
**After:** `PaymentStrategy` interface with concrete implementations (`CreditCardPayment`, `PayPalPayment`, `BitcoinPayment`).

### 5. Eliminating Duplicate Code - Extract Method
**File:** `OrderValidator.java`

Extracting repeated validation logic into reusable methods.

**Before:** Duplicate validation in `processOrder()` and `processRefund()`.
**After:** Shared `validateOrder()` and `validatePayment()` methods.

### 6. Eliminating Duplicate Code - Using Inheritance
**File:** `Dog.java`

Moving common behavior to a base class to eliminate duplication.

**Before:** Duplicate `eat()` and `sleep()` methods in `Dog` and `Cat`.
**After:** Abstract `Animal` base class with common behavior.

### 7. Eliminating Duplicate Code - Using Utility Classes
**File:** `OrderCalculator.java`

Centralizing reusable logic in a utility class.

**Before:** Duplicate `calculateTotal()` method in `OrderCalculator` and `InvoiceGenerator`.
**After:** Shared static method in `OrderUtils`.

### 8. Eliminating Duplicate Code - Using Composition
**File:** `CompositionExample.java`

Using composition to share behavior between classes.

**Before:** Duplicate calculation logic in `OrderCalculator` and `DiscountCalculator`.
**After:** Shared `CalculationService` component injected via constructors.

## How to Run

### Using javac and java:
```bash
# Compile
javac src/main/java/com/refactoring/*.java -d src/main/java

# Run
java -cp src/main/java com.refactoring.Main
```

### Using Maven (if pom.xml is added):
```bash
mvn compile exec:java -Dexec.mainClass="com.refactoring.Main"
```

## Git Commit History

The project contains 16 commits demonstrating the refactoring process:
- 8 "before" commits showing the original code
- 8 "after refactoring" commits showing the improved code

Each refactoring technique has two commits:
1. `before : [Technique Name]`
2. `after refactoring : [Technique Name]`

## Benefits of Refactoring

- **Improved Readability:** Code is easier to understand and navigate
- **Better Maintainability:** Changes are localized and easier to make
- **Enhanced Reusability:** Common logic is extracted and reused
- **Reduced Duplication:** DRY principle is followed
- **Better Testability:** Smaller methods are easier to test
- **Adherence to SOLID Principles:** Open/Closed, Single Responsibility, etc.

## Learning Resources

- *Refactoring: Improving the Design of Existing Code* by Martin Fowler
- *Clean Code* by Robert C. Martin
- [Refactoring.com](https://refactoring.com)

## License

This is an educational project for learning refactoring techniques.
=======
## Related Labs
- [Lab 01: Python Development with VS Code](docs/lab01-python-test.md)
- [Lab 02: Building Java Applications Using Gradle](docs/gradle-lan.md)
- [Lab 03: Refactoring Java code using VS Code](docs/refactoring-lab.md)
>>>>>>> upstream/main
