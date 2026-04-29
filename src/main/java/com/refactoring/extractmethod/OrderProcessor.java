package com.refactoring.extractmethod;

import java.util.List;

// ─── Supporting Classes ───────────────────────────────────────────

class Item {
    private String name;
    private double price;
    private int quantity;

    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName()    { return name; }
    public double getPrice()   { return price; }
    public int getQuantity()   { return quantity; }
}

class Customer {
    private String name;
    private boolean isMember;

    public Customer(String name, boolean isMember) {
        this.name = name;
        this.isMember = isMember;
    }

    public String getName()    { return name; }
    public boolean isMember()  { return isMember; }
}

class Order {
    private Customer customer;
    private List<Item> items;

    public Order(Customer customer, List<Item> items) {
        this.customer = customer;
        this.items = items;
    }

    public Customer getCustomer() { return customer; }
    public List<Item> getItems()  { return items; }
}

// ─── ✅ AFTER Refactoring: Extract Method ─────────────────────────

/**
 * بدل دالة واحدة طويلة تفعل كل شيء،
 * استخرجنا كل مهمة لدالة خاصة بها
 */
public class OrderProcessor {

    // الدالة الرئيسية أصبحت قصيرة وواضحة
    public void printOrderSummary(Order order) {
        double totalPrice = calculateTotalPrice(order.getItems());
        totalPrice = applyDiscount(totalPrice, order.getCustomer().isMember());
        printSummary(order, totalPrice);
    }

    // مهمة واحدة: حساب السعر الإجمالي
    private double calculateTotalPrice(List<Item> items) {
        double totalPrice = 0;
        for (Item item : items) {
            totalPrice += item.getPrice() * item.getQuantity();
        }
        return totalPrice;
    }

    // مهمة واحدة: تطبيق الخصم
    private double applyDiscount(double totalPrice, boolean isMember) {
        if (isMember) {
            return totalPrice * 0.9; // خصم 10% للأعضاء
        }
        return totalPrice;
    }

    // مهمة واحدة: طباعة الملخص
    private void printSummary(Order order, double totalPrice) {
        System.out.println("Order Summary:");
        System.out.println("Customer: " + order.getCustomer().getName());
        printItems(order.getItems());
        System.out.printf("Total Price: $%.2f%n", totalPrice);
    }

    // مهمة واحدة: طباعة العناصر
    private void printItems(List<Item> items) {
        System.out.println("Items:");
        for (Item item : items) {
            System.out.printf("  - %s: %d x $%.2f = $%.2f%n",
                item.getName(), item.getQuantity(),
                item.getPrice(), item.getQuantity() * item.getPrice());
        }
    }

    public static void main(String[] args) {
        Customer customer = new Customer("Ahmed", true);
        List<Item> items = List.of(
            new Item("Laptop", 999.99, 1),
            new Item("Mouse",   29.99, 2)
        );
        Order order = new Order(customer, items);
        new OrderProcessor().printOrderSummary(order);
    }
}
