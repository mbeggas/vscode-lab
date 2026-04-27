import java.util.List;

private Payment payment;
public Payment getPayment() { return payment; }

class Order {
    private Customer customer;
    private List<Item> items;

    public Customer getCustomer() {
        return customer;
    }

    public List<Item> getItems() {
        return items;
    }
}

public double getTotalAmount() { return 100; } // مؤقت