# Refactoring Lab - Completed Tasks

## Overview
This project demonstrates practical refactoring techniques on Java code with unit tests to validate that refactoring maintains behavior.

## Project Structure
```
refactoring-lab/
├── src/
│   └── main/java/com/example/refactoring/
│       ├── App.java                 (Entry point)
│       ├── Calculator.java          (Example 1: Rename Variables/Methods)
│       ├── CalculatorTest.java
│       ├── OrderProcessor.java      (Example 2: Extract Method)
│       ├── OrderProcessorTest.java
│       ├── Order.java
│       ├── Customer.java
│       └── Item.java
├── build.ps1                        (Build and test script)
└── build.gradle                     (Gradle configuration)
```

## Refactoring Tasks Completed

### 1. ✓ Calculate Basic Project Structure  
- Created Gradle project with Java 11
- Set up source and test directories
- Configured build system

### 2. ✓ Added Code Examples  
- **Calculator.java**: Example of unclear variable and method names
- **OrderProcessor.java**: Example of a method doing too much

### 3. ✓ Wrote and Ran Tests  
All tests pass successfully:
```
✓ CalculatorTest (3 tests)
  - testCalcMethod
  - testCalcWithPositiveNumbers
  - testCalcWithDifferentNumbers

✓ OrderProcessorTest (3 tests)
  - testOrderProcessorWithMemberDiscount
  - testOrderProcessorWithNonMember
  - testOrderProcessorWithMultipleItems
```

### 4. ✓ Refactored Code (Commit 1: Rename Variables/Methods)
**Before:**
```java
public double calc(double a, double b) {
    double x = a + b;
    double y = a * b;
    return x / y;
}

public void prtRes(double res) {
    System.out.println("Result: " + res);
}
```

**After:**
```java
public double calculateSumProductRatio(double num1, double num2) {
    double sum = num1 + num2;
    double product = num1 * num2;
    return sum / product;
}

public void printResult(double result) {
    System.out.println("Result: " + result);
}
```

**Changes:**
- `calc` → `calculateSumProductRatio`
- `prtRes` → `printResult`
- `a`, `b` → `num1`, `num2`
- `x` → `sum`, `y` → `product`

**Result:** ✓ All tests still pass

### 5. ✓ Refactored Code (Commit 2: Extract Method)
**Before:**
```java
public void printOrderSummary(Order order) {
    // Calculate total price
    double totalPrice = 0;
    for (Item item : order.getItems()) {
        totalPrice += item.getPrice() * item.getQuantity();
    }

    // Apply discount
    if (order.getCustomer().isMember()) {
        totalPrice *= 0.9; // 10% discount for members
    }

    // Print summary
    System.out.println("Order Summary:");
    // ... more printing code ...
}
```

**After:**
```java
public void printOrderSummary(Order order) {
    double totalPrice = calculateTotalPrice(order.getItems());
    totalPrice = applyDiscount(totalPrice, order.getCustomer().isMember());
    printSummary(order, totalPrice);
}

private double calculateTotalPrice(List<Item> items) { ... }
private double applyDiscount(double totalPrice, boolean isMember) { ... }
private void printSummary(Order order, double totalPrice) { ... }
private void printItems(List<Item> items) { ... }
```

**Changes:**
- Extracted `calculateTotalPrice()` method
- Extracted `applyDiscount()` method  
- Extracted `printSummary()` method
- Extracted `printItems()` method
- Main method now clearly shows high-level flow

**Result:** ✓ All tests still pass

### 6. ✓ Reran Tests After Refactoring  
All tests pass after each refactoring step, confirming behavior is unchanged.

## Git Commit History

```
commit 6173ab1 - refactor: Extract methods in OrderProcessor for better readability
commit 5f8b287 - refactor: Rename Calculator variables and methods for clarity
commit f994cdc - init: Create Gradle project with Calculator and OrderProcessor examples
```

## Benefits of Refactoring Demonstrated

1. **Improved Readability**
   - Clear method names make code self-documenting
   - Variables have meaningful names
   - High-level logic is easy to follow

2. **Better Maintainability**
   - Smaller methods are easier to understand
   - Changes only need to be made in one place
   - Each method has a single responsibility

3. **Easier Testing**
   - Extracted methods can be tested independently
   - Logic is clearer for test writers

4. **Code Reusability**
   - `calculateTotalPrice()` can be reused elsewhere
   - `applyDiscount()` can be used by other methods

## How to Build and Test

```bash
# Navigate to project directory
cd refactoring-lab

# Build and run tests (PowerShell)
powershell -ExecutionPolicy Bypass -File build.ps1

# Or compile manually
javac -d bin/main src/main/java/com/example/refactoring/*.java
java -cp bin/main com.example.refactoring.App
```

## Key Learnings

✓ Use meaningful variable and method names  
✓ Keep methods small and focused (single responsibility)  
✓ Write tests before refactoring  
✓ Refactor in small steps with git commits  
✓ Run tests after each refactoring to ensure behavior is preserved  

## References

See the lecture notes in `../refactoring.md` for detailed explanations of:
- Rename Variables/Methods Refactoring
- Extract Method Refactoring
- Other refactoring techniques
