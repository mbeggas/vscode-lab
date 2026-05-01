package com.example.refactoring;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrderProcessorTest {

    @Test
    public void testPrintOrderSummaryNonMember() {
        Customer customer = new Customer("Alice", false);
        Item i1 = new Item("Book", 10.0, 2);
        Item i2 = new Item("Pen", 1.5, 4);
        Order order = new Order(customer, List.of(i1, i2));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream old = System.out;
        System.setOut(ps);
        try {
            new OrderProcessor().printOrderSummary(order);
        } finally {
            System.out.flush();
            System.setOut(old);
        }

        String out = baos.toString();
        assertTrue(out.contains("Customer: Alice"));
        assertTrue(out.contains("Book"));
        assertTrue(out.contains("Pen"));
        assertTrue(out.contains("Total Price: $"));
        assertTrue(out.contains("Total Price: $26.00"));
    }

    @Test
    public void testPrintOrderSummaryMemberDiscount() {
        Customer customer = new Customer("Bob", true);
        Item i1 = new Item("T-shirt", 20.0, 1);
        Order order = new Order(customer, List.of(i1));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream old = System.out;
        System.setOut(ps);
        try {
            new OrderProcessor().printOrderSummary(order);
        } finally {
            System.out.flush();
            System.setOut(old);
        }

        String out = baos.toString();
        // 20.0 with 10% discount => 18.00
        assertTrue(out.contains("Customer: Bob"));
        assertTrue(out.contains("Total Price: $18.00"));
    }
}
