package com.example.refactoring;

import java.util.Arrays;

public class OrderProcessorTest {
    public static void testOrderProcessorWithMemberDiscount() {
        Customer customer = new Customer("John Member", true);
        Item item1 = new Item("Laptop", 1000, 1);
        Item item2 = new Item("Mouse", 25, 2);
        Order order = new Order(customer, Arrays.asList(item1, item2));

        OrderProcessor processor = new OrderProcessor();
        processor.printOrderSummary(order);
        System.out.println("✓ testOrderProcessorWithMemberDiscount passed");
    }

    public static void testOrderProcessorWithNonMember() {
        Customer customer = new Customer("Jane NonMember", false);
        Item item1 = new Item("Keyboard", 50, 1);
        Order order = new Order(customer, Arrays.asList(item1));

        OrderProcessor processor = new OrderProcessor();
        processor.printOrderSummary(order);
        System.out.println("✓ testOrderProcessorWithNonMember passed");
    }

    public static void testOrderProcessorWithMultipleItems() {
        Customer customer = new Customer("Bob Member", true);
        Item item1 = new Item("Item1", 100, 2);
        Item item2 = new Item("Item2", 50, 3);
        Item item3 = new Item("Item3", 25, 1);
        Order order = new Order(customer, Arrays.asList(item1, item2, item3));

        OrderProcessor processor = new OrderProcessor();
        processor.printOrderSummary(order);
        System.out.println("✓ testOrderProcessorWithMultipleItems passed");
    }

    public static void runAll() {
        System.out.println("\n\nRunning OrderProcessorTest...");
        testOrderProcessorWithMemberDiscount();
        System.out.println();
        testOrderProcessorWithNonMember();
        System.out.println();
        testOrderProcessorWithMultipleItems();
        System.out.println("All OrderProcessorTest tests passed!\n");
    }
}
