package com.refactoring;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Refactoring Examples Demo ===\n");

        // Example 1: Extract Method Refactoring
        System.out.println("--- Example 1: Extract Method Refactoring ---");
        Order order = createTestOrder();
        OrderProcessor orderProcessor = new OrderProcessor();
        orderProcessor.printOrderSummary(order);
        System.out.println();

        // Example 2: Polymorphism
        System.out.println("--- Example 2: Replace Nested Conditional with Polymorphism ---");
        Employee manager = new Manager();
        Employee developer = new Developer();
        Employee intern = new Intern();
        System.out.println("Manager bonus: $" + manager.calculateBonus());
        System.out.println("Developer bonus: $" + developer.calculateBonus());
        System.out.println("Intern bonus: $" + intern.calculateBonus());
        System.out.println();

        // Example 3: Guard Clauses
        System.out.println("--- Example 3: Simplify Conditionals using Guard Clauses ---");
        DiscountCalculator discountCalculator = new DiscountCalculator();
        Order smallOrder = new Order();
        smallOrder.totalAmount = 50;
        smallOrder.customer = new Customer();
        smallOrder.customer.name = "Regular Customer";
        smallOrder.customer.isPremium = false;
        
        Order largeOrder = new Order();
        largeOrder.totalAmount = 200;
        Customer premiumCustomer = new Customer();
        premiumCustomer.name = "Premium Customer";
        premiumCustomer.isPremium = true;
        largeOrder.customer = premiumCustomer;
        
        System.out.println("Small order discount: " + (discountCalculator.calculateDiscount(smallOrder) * 100) + "%");
        System.out.println("Large order discount (premium): " + (discountCalculator.calculateDiscount(largeOrder) * 100) + "%");
        System.out.println();

        // Example 4: Strategy Pattern
        System.out.println("--- Example 4: Simplify Conditionals using Strategy Pattern ---");
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.setPaymentStrategy(new CreditCardPayment());
        paymentProcessor.processPayment(100.0);
        paymentProcessor.setPaymentStrategy(new PayPalPayment());
        paymentProcessor.processPayment(50.0);
        paymentProcessor.setPaymentStrategy(new BitcoinPayment());
        paymentProcessor.processPayment(200.0);
        System.out.println();

        // Example 5: Extract Method (Duplicate Code)
        System.out.println("--- Example 5: Eliminating Duplicate Code - Extract Method ---");
        OrderValidator orderValidator = new OrderValidator();
        try {
            orderValidator.processOrder(order);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();

        // Example 6: Inheritance
        System.out.println("--- Example 6: Eliminating Duplicate Code - Using Inheritance ---");
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.eat();
        dog.sleep();
        cat.eat();
        cat.sleep();
        System.out.println();

        // Example 7: Utility Classes
        System.out.println("--- Example 7: Eliminating Duplicate Code - Using Utility Classes ---");
        OrderCalculator orderCalculator = new OrderCalculator();
        InvoiceGenerator invoiceGen = new InvoiceGenerator();
        System.out.println("OrderCalculator total: $" + orderCalculator.calculateTotal(order));
        System.out.println("InvoiceGenerator total: $" + invoiceGen.calculateTotal(order));
        System.out.println();

        // Example 8: Composition
        System.out.println("--- Example 8: Eliminating Duplicate Code - Using Composition ---");
        CalculationService calculationService = new CalculationService();
        OrderCalc orderCalc = new OrderCalc(calculationService);
        DiscountCalc discountCalc = new DiscountCalc(calculationService);
        double orderTotal = orderCalc.calculateOrderTotal(100.0, 0.1);
        System.out.println("Order Total: $" + orderTotal);
        double discountedTotal = discountCalc.calculateDiscountedTotal(100.0, 0.1, 0.2);
        System.out.println("Discounted Total: $" + discountedTotal);
    }

    private static Order createTestOrder() {
        Order order = new Order();
        Customer customer = new Customer();
        customer.name = "John Doe";
        customer.isMember = true;
        order.customer = customer;
        
        List<Item> items = new ArrayList<>();
        Item item1 = new Item();
        item1.name = "Laptop";
        item1.price = 1000;
        item1.quantity = 1;
        items.add(item1);
        
        Item item2 = new Item();
        item2.name = "Mouse";
        item2.price = 50;
        item2.quantity = 2;
        items.add(item2);
        
        order.items = items;
        return order;
    }
}
