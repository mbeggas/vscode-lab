package org.example;

import org.junit.Test;
import java.util.List;

public class OrderProcessorTest {
    @Test
    public void testPrintOrderSummary() {
        Customer customer = new Customer("Alice", true, false);
        List<Item> items = List.of(new Item("Book", 50.0, 2));
        Order order = new Order(customer, items, 100.0);
        new OrderProcessor().printOrderSummary(order);
    }
}