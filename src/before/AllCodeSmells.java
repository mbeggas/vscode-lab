import java.util.List;
import java.util.ArrayList;

// ── 1. Bad Names ─────────────────────────────────────────────
class Calculator {
    public double calc(double a, double b) {
        double x = a + b;
        double y = a * b;
        return x / y;
    }

    public void prtRes(double res) {
        System.out.println("Result: " + res);
    }
}

// ── 2. Long Method ────────────────────────────────────────────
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

class OrderProcessorBefore {
    public void printOrderSummary(Order order) {
        double totalPrice = 0;
        for (Item item : order.getItems()) {
            totalPrice += item.getPrice() * item.getQuantity();
        }
        if (order.getCustomer().isMember()) {
            totalPrice *= 0.9;
        }
        System.out.println("Order Summary:");
        System.out.println("Customer: " + order.getCustomer().getName());
        System.out.println("Items:");
        for (Item item : order.getItems()) {
            System.out.println("  - " + item.getName() + ": "
                + item.getQuantity() + " x $" + item.getPrice());
        }
        System.out.printf("Total Price: $%.2f%n", totalPrice);
    }
}

// ── 3. Nested Conditional ─────────────────────────────────────
class EmployeeBefore {
    public double calculateBonus(String type) {
        if (type.equals("Manager")) {
            return 5000;
        } else if (type.equals("Developer")) {
            return 3000;
        } else {
            return 1000;
        }
    }
}

// ── 4. Nested Conditional (Guard Clauses) ─────────────────────
class OrderWithAmount {
    private double totalAmount;
    private Customer customer;

    public OrderWithAmount(double totalAmount, Customer customer) {
        this.totalAmount = totalAmount;
        this.customer = customer;
    }
    public double getTotalAmount()  { return totalAmount; }
    public Customer getCustomer()   { return customer; }
}

class DiscountCalculatorBefore {
    public double calculateDiscount(OrderWithAmount order) {
        double discount = 0.0;
        if (order.getTotalAmount() > 100) {
            if (order.getCustomer().isMember()) {
                discount = 0.2;
            } else {
                discount = 0.1;
            }
        }
        return discount;
    }
}

// ── 5. Payment ────────────────────────────────────────────────
class PaymentProcessorBefore {
    public void processPayment(String paymentMethod, double amount) {
        if (paymentMethod.equals("CreditCard")) {
            System.out.println("Processing credit card payment of $" + amount);
        } else if (paymentMethod.equals("PayPal")) {
            System.out.println("Processing PayPal payment of $" + amount);
        } else if (paymentMethod.equals("Bitcoin")) {
            System.out.println("Processing Bitcoin payment of $" + amount);
        } else {
            throw new IllegalArgumentException("Unknown payment method");
        }
    }
}

// ── 6. Duplicate Code ─────────────────────────────────────────
class Dog {
    public void eat()   { System.out.println("Dog is eating"); }
    public void sleep() { System.out.println("Dog is sleeping"); }
}

class Cat {
    public void eat()   { System.out.println("Cat is eating"); }
    public void sleep() { System.out.println("Cat is sleeping"); }
}