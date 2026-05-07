public class OrderProcessor {
    public void printOrderSummary(Order order) {
        // Calculate total price
        double totalPrice = calculateTotalPrice(order);

        // Apply discount
        totalPrice = applyDiscount(order, totalPrice);

        // Print summary
        System.out.println("Order Summary:");
        System.out.println("Customer: " + order.getCustomer().getName());
        System.out.println("Items:");
        printItems(order);
        System.out.printf("Total Price: $%.2f%n", totalPrice);
    }

    private static void printItems(Order order) {
        for (Item item : order.getItems()) {
            System.out.println("  - " + item.getName() + ": " + item.getQuantity() + " x $" + item.getPrice() + " = $" + (item.getQuantity() * item.getPrice()));
        }
    }

    private static double applyDiscount(Order order, double totalPrice) {
        if (order.getCustomer().isMember()) {
            totalPrice *= 0.9; // 10% discount for members
        }
        return totalPrice;
    }

    private static double calculateTotalPrice(Order order) {
        double totalPrice = 0;
        for (Item item : order.getItems()) {
            totalPrice += item.getPrice() * item.getQuantity();
        }
        return totalPrice;
    }
}