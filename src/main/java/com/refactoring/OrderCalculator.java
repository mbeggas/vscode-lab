package com.refactoring;

class OrderUtils {
    public static double calculateTotal(Order order) {
        double total = 0;
        for (Item item : order.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }
}

class OrderCalculator {
    public double calculateTotal(Order order) {
        return OrderUtils.calculateTotal(order);
    }
}

class InvoiceGenerator {
    public double calculateTotal(Order order) {
        return OrderUtils.calculateTotal(order);
    }
}
