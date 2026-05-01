package org.example;

public class OrderProcessor {

    public void printOrderSummary(Order order) {
        double totalPrice = calculateTotal(order);
        totalPrice = applyDiscount(order, totalPrice);

        printHeader(order);
        printItems(order);
        printTotal(totalPrice);
    }

    private double calculateTotal(Order order) {
        double total = 0;
        for (Item item : order.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    private double applyDiscount(Order order, double total) {
        if (order.getCustomer().isMember()) {
            return total * 0.9;
        }
        return total;
    }

    private void printHeader(Order order) {
        System.out.println("Order Summary:");
        System.out.println("Customer: " + order.getCustomer().getName());
    }

    private void printItems(Order order) {
        for (Item item : order.getItems()) {
            System.out.println("  - " + item.getName());
        }
    }

    private void printTotal(double total) {
        System.out.printf("Total Price: $%.2f%n", total);
    }
}