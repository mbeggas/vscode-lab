package org.example;
import java.util.List;

public class OrderProcessor {
    public void printOrderSummary(Order order) {
        double totalPrice = calculateTotalPrice(order.getItems());
        totalPrice = applyDiscount(totalPrice, order.getCustomer().isMember());
        
        System.out.println("Order Summary for: " + order.getCustomer().getName());
        for (Item item : order.getItems()) {
            System.out.println("- " + item.getName() + ": " + item.getQuantity());
        }
        System.out.printf("Total Price: $%.2f%n", totalPrice);
    }

    private double calculateTotalPrice(List<Item> items) {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    private double applyDiscount(double total, boolean isMember) {
        return isMember ? total * 0.9 : total;
    }
}