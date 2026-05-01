package org.example;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    public void testCalc() {
        Calculator c = new Calculator();
        double result = c.calculate(2, 3);
        assertTrue(result > 0);
    }
}