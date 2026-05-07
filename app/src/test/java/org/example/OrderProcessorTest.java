package org.example;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class OrderProcessorTest {
    @Test
    public void testPrintOrderSummaryMember() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Customer customer = new Customer("Alice", true);
        List<Item> items = List.of(new Item("Book", 10.0, 2));
        Order order = new Order(customer, items);
        new OrderProcessor().printOrderSummary(order);

        String output = out.toString();
        assertTrue(output.contains("Alice"));
        assertTrue(output.contains("18.00"));
        System.setOut(System.out);
    }

    @Test
    public void testPrintOrderSummaryNonMember() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        Customer customer = new Customer("Bob", false);
        List<Item> items = List.of(new Item("Pen", 5.0, 3));
        Order order = new Order(customer, items);
        new OrderProcessor().printOrderSummary(order);

        String output = out.toString();
        assertTrue(output.contains("Bob"));
        assertTrue(output.contains("15.00"));
        System.setOut(System.out);
    }
}
