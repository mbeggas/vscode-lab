import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // اختبار Calculator
        Calculator calc = new Calculator();
        calc.printResult(calc.calculateSumProductRatio(4, 2));

        // اختبار OrderProcessor
        Customer customer = new Customer("Nour", true);
        List<Item> items = Arrays.asList(
            new Item("Book", 20.0, 3),
            new Item("Pen", 5.0, 2)
        );
        Order order = new Order(customer, items);
        OrderProcessor processor = new OrderProcessor();
        processor.printOrderSummary(order);
    }
}