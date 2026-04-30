import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Rename
        Calculator calc = new Calculator();
        double res = calc.calculateSumProductRatio(4, 2);
        calc.printResult(res);

        // Extract Method
        Customer c = new Customer("Ali", true);
        List<Item> items = Arrays.asList(
            new Item("Book", 10, 2),
            new Item("Pen", 2, 5)
        );
        Order order = new Order(c, items);

        OrderProcessor op = new OrderProcessor();
        op.printSummary(order);

        // Polymorphism
        Employee e = new Manager();
        System.out.println("Bonus: " + e.calculateBonus());

        // Strategy
        PaymentProcessor pp = new PaymentProcessor();
        pp.setStrategy(new PayPalPayment());
        pp.process(100);
    }
}