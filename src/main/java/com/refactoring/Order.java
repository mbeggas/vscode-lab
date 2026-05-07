package com.refactoring;

import java.util.List;

public class Order {
    private Customer customer;
    private List<Item> items;
    private double totalAmount;
    private Payment payment;

    public Customer getCustomer() {
        return customer;
    }

    public List<Item> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public Payment getPayment() {
        return payment;
    }
}
