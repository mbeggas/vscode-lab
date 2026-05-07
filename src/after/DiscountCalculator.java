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

class OrderWithAmount {
    private double totalAmount;
    private Customer customer;

    public OrderWithAmount(double totalAmount, Customer customer) {
        this.totalAmount = totalAmount;
        this.customer = customer;
    }
    public double getTotalAmount() { return totalAmount; }
    public Customer getCustomer()  { return customer; }
}

public class DiscountCalculator {

    public double calculateDiscount(OrderWithAmount order) {
        if (order.getTotalAmount() <= 100) {
            return 0.0; // Guard: no discount for small orders
        }

        if (order.getCustomer().isMember()) {
            return 0.2; // 20% discount for premium customers
        }

        return 0.1; // 10% discount for regular customers
    }

    public static void main(String[] args) {
        DiscountCalculator dc = new DiscountCalculator();

        Customer regular = new Customer("Bob",   false);
        Customer premium = new Customer("Alice", true);

        System.out.println(dc.calculateDiscount(new OrderWithAmount(50,  regular))); // 0.0
        System.out.println(dc.calculateDiscount(new OrderWithAmount(200, regular))); // 0.1
        System.out.println(dc.calculateDiscount(new OrderWithAmount(200, premium))); // 0.2
    }
}
