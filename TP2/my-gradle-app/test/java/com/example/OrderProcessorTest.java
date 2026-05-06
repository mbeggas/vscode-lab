package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrderProcessorTest {

    @Test
    public void testOrderCalculation() {

        Customer customer = new Customer("Adel", true);

        Item item1 = new Item("A", 10, 2); // 20
        Item item2 = new Item("B", 5, 2);  // 10

        Order order = new Order(customer, List.of(item1, item2));

        OrderProcessor processor = new OrderProcessor();

        double total = processor.calculateTotalPrice(order.getItems());
        double discounted = processor.applyDiscount(total, order.getCustomer().isMember());

        assertEquals(30, total);
        assertEquals(27, discounted);
    }
}