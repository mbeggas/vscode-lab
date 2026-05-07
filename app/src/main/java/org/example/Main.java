package org.example;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        double result = calc.calculateSumProductRatio(3, 2);
        calc.printResult(result);

        System.out.println("---");

        Customer customer = new Customer("Alice", true);
        java.util.List<Item> items = java.util.List.of(new Item("Book", 10.0, 2));
        Order order = new Order(customer, items);
        new OrderProcessor().printOrderSummary(order);
    }
}
