package com.refactoring.duplicatecode;

import java.util.List;

/**
 * ✅ AFTER Refactoring: Eliminating Duplicate Code
 * نُظهر هنا 3 أساليب لإزالة الكود المكرر:
 *   1. Extract Method
 *   2. Inheritance
 *   3. Composition
 */

// ═══════════════════════════════════════════════════════════════════
// 1. Extract Method — إزالة التكرار باستخراج دوال مشتركة
// ═══════════════════════════════════════════════════════════════════

class Payment {
    private double amount;
    public Payment(double amount) { this.amount = amount; }
    public double getAmount() { return amount; }
}

class Item {
    private String name;
    public Item(String name) { this.name = name; }
    public String getName() { return name; }
}

class Customer {
    private String name;
    public Customer(String name) { this.name = name; }
    public String getName() { return name; }
}

class Order {
    private Customer customer;
    private List<Item> items;
    private Payment payment;

    public Order(Customer customer, List<Item> items, Payment payment) {
        this.customer = customer;
        this.items = items;
        this.payment = payment;
    }

    public Customer getCustomer() { return customer; }
    public List<Item> getItems()  { return items; }
    public Payment getPayment()   { return payment; }
}

class OrderProcessor {
    public void processOrder(Order order) {
        validateOrder(order);         // ✅ دالة مشتركة
        System.out.println("Processing order for: " + order.getCustomer().getName());
        validatePayment(order.getPayment());  // ✅ دالة مشتركة
        System.out.println("Payment: $" + order.getPayment().getAmount());
    }

    public void processRefund(Order order) {
        validateOrder(order);         // ✅ نفس الدالة — لا تكرار
        System.out.println("Refund for: " + order.getCustomer().getName());
        validatePayment(order.getPayment());  // ✅ نفس الدالة
        System.out.println("Refunding: $" + order.getPayment().getAmount());
    }

    private void validateOrder(Order order) {
        if (order.getItems().isEmpty())
            throw new IllegalArgumentException("Order must have at least one item");
        if (order.getCustomer() == null)
            throw new IllegalArgumentException("Order must have a customer");
    }

    private void validatePayment(Payment payment) {
        if (payment == null)
            throw new IllegalArgumentException("Order must have a payment method");
        if (payment.getAmount() <= 0)
            throw new IllegalArgumentException("Payment amount must be > 0");
    }
}


// ═══════════════════════════════════════════════════════════════════
// 2. Inheritance — إزالة التكرار باستخدام الوراثة
// ═══════════════════════════════════════════════════════════════════

abstract class Animal {
    // دوال مشتركة في الكلاس الأب
    public void eat() {
        System.out.println(getClass().getSimpleName() + " is eating");
    }

    public void sleep() {
        System.out.println(getClass().getSimpleName() + " is sleeping");
    }
}

class Dog extends Animal { /* لا تكرار */ }
class Cat extends Animal { /* لا تكرار */ }


// ═══════════════════════════════════════════════════════════════════
// 3. Composition — إزالة التكرار باستخدام التركيب
// ═══════════════════════════════════════════════════════════════════

class CalculationService {
    public double calculateTotal(double subtotal, double taxRate) {
        return subtotal + (subtotal * taxRate);
    }

    public double applyDiscount(double total, double discountRate) {
        return total * (1 - discountRate);
    }
}

class OrderCalculator {
    private final CalculationService service; // ✅ تركيب

    public OrderCalculator(CalculationService service) {
        this.service = service;
    }

    public double calculateOrderTotal(double subtotal, double taxRate) {
        return service.calculateTotal(subtotal, taxRate);
    }
}

class DiscountCalculator {
    private final CalculationService service; // ✅ نفس الـ service — لا تكرار

    public DiscountCalculator(CalculationService service) {
        this.service = service;
    }

    public double calculateDiscountedTotal(double subtotal, double taxRate, double discountRate) {
        double total = service.calculateTotal(subtotal, taxRate);
        return service.applyDiscount(total, discountRate);
    }
}


// ─── Main ─────────────────────────────────────────────────────────

public class DuplicateCodeDemo {
    public static void main(String[] args) {
        // 1. Extract Method
        System.out.println("=== Extract Method ===");
        Order order = new Order(
            new Customer("Youssef"),
            List.of(new Item("Book")),
            new Payment(150.0)
        );
        OrderProcessor processor = new OrderProcessor();
        processor.processOrder(order);
        processor.processRefund(order);

        // 2. Inheritance
        System.out.println("\n=== Inheritance ===");
        new Dog().eat();
        new Cat().sleep();

        // 3. Composition
        System.out.println("\n=== Composition ===");
        CalculationService calcService = new CalculationService();
        OrderCalculator orderCalc = new OrderCalculator(calcService);
        DiscountCalculator discountCalc = new DiscountCalculator(calcService);

        System.out.printf("Order Total: $%.2f%n",
            orderCalc.calculateOrderTotal(100.0, 0.1));
        System.out.printf("Discounted Total: $%.2f%n",
            discountCalc.calculateDiscountedTotal(100.0, 0.1, 0.2));
    }
}
