package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrderProcessorTest {
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testMemberReceivesDiscount() {
        Customer customer = new Customer("Alice", true);
        Item item = new Item("Widget", 55.0, 1);
        Order order = new Order(customer, Arrays.asList(item));

        new OrderProcessor().printOrderSummary(order);

        assertTrue(outputStream.toString().contains("$49.50"));
    }

    @Test
    void testNonMemberPaysFullPrice() {
        Customer customer = new Customer("Bob", false);
        Item item = new Item("Gadget", 1000.0, 1);
        Order order = new Order(customer, Arrays.asList(item));

        new OrderProcessor().printOrderSummary(order);

        assertTrue(outputStream.toString().contains("$1000.00"));
    }

    @Test
    void testEmptyItemListPrintsZero() {
        Customer customer = new Customer("Carol", false);
        Order order = new Order(customer, List.of());

        new OrderProcessor().printOrderSummary(order);

        assertTrue(outputStream.toString().contains("$0.00"));
    }
}
