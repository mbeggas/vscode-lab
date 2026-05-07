import org.junit.jupiter.api.Test;
import java.util.List;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class OrderProcessorTest {

    @Test
    void testPrintOrderSummary_withMember() {
        // إعداد البيانات
        Customer customer = new Customer("Ali", true);
        Item item = new Item("Book", 10.0, 2);
        Order order = new Order(customer, List.of(item));

        // التقاط الـ output
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        new OrderProcessor().printOrderSummary(order);

        String output = out.toString();
        assertTrue(output.contains("Ali"));
        assertTrue(output.contains("18.00")); // 20 * 0.9 = 18 (خصم 10%)
    }

    @Test
    void testPrintOrderSummary_withoutMember() {
        Customer customer = new Customer("Sara", false);
        Item item = new Item("Pen", 5.0, 4);
        Order order = new Order(customer, List.of(item));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        new OrderProcessor().printOrderSummary(order);

        String output = out.toString();
        assertTrue(output.contains("Sara"));
        assertTrue(output.contains("20.00")); // 5*4 = 20 بدون خصم
    }
}