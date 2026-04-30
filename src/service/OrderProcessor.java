import java.util.*;

class Item {
    String name;
    double price;
    int quantity;

    Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

class Customer {
    String name;
    boolean isMember;

    Customer(String name, boolean isMember) {
        this.name = name;
        this.isMember = isMember;
    }
}

class Order {
    Customer customer;
    List<Item> items;

    Order(Customer customer, List<Item> items) {
        this.customer = customer;
        this.items = items;
    }
}

public class OrderProcessor {

    public double calculateTotalPrice(List<Item> items) {
        double total = 0;
        for (Item item : items) {
            total += item.price * item.quantity;
        }
        return total;
    }

    public double applyDiscount(double total, boolean isMember) {
        if (isMember) return total * 0.9;
        return total;
    }

    public void printSummary(Order order) {
        double total = calculateTotalPrice(order.items);
        total = applyDiscount(total, order.customer.isMember);

        System.out.println("Customer: " + order.customer.name);
        System.out.println("Total: " + total);
    }
}