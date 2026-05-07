import java.util.List;
import java.util.ArrayList;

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

public class OrderProcessor {

    public void printOrderSummary(Order order) {
        double totalPrice = calculateTotalPrice(order.getItems());
        totalPrice = applyDiscount(totalPrice, order.getCustomer().isMember());
        printSummary(order, totalPrice);
    }

    private double calculateTotalPrice(List<Item> items) {
        double totalPrice = 0;
        for (Item item : items) {
            totalPrice += item.getPrice() * item.getQuantity();
        }
        return totalPrice;
    }

    private double applyDiscount(double totalPrice, boolean isMember) {
        if (isMember) {
            return totalPrice * 0.9;
        }
        return totalPrice;
    }

    private void printSummary(Order order, double totalPrice) {
        System.out.println("Order Summary:");
        System.out.println("Customer: " + order.getCustomer().getName());
        printItems(order.getItems());
        System.out.printf("Total Price: $%.2f%n", totalPrice);
    }

    private void printItems(List<Item> items) {
        System.out.println("Items:");
        for (Item item : items) {
            System.out.println("  - " + item.getName() + ": "
                + item.getQuantity() + " x $" + item.getPrice());
        }
    }

    public static void main(String[] args) {
        Customer customer = new Customer("Alice", true);
        List<Item> items = new ArrayList<>();
        items.add(new Item("Laptop", 999.99, 1));
        items.add(new Item("Mouse",  29.99,  2));
        Order order = new Order(customer, items);
        new OrderProcessor().printOrderSummary(order);
    }
}
