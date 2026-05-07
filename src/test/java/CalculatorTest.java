import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void testCalc() {
        Calculator calculator = new Calculator();
        double result = calculator.calculateRatio(4, 2);
        assertEquals(0.75, result);  // ✅ 6/8 = 0.75
    }

    @Test
    void testCalcWithDifferentValues() {
        Calculator calculator = new Calculator();
        double result = calculator.calculateRatio(3, 6);
        // (3+6)/(3*6) = 9/18 = 0.5
        assertEquals(0.5, result);
    }
}