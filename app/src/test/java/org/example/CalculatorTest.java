package org.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorTest {
    @Test
    public void testCalculateSumProductRatio() {
        Calculator calc = new Calculator();
        // (10 + 2) / (10 * 2) = 12 / 20 = 0.6
        double result = calc.calculateSumProductRatio(10, 2);
        assertEquals(0.6, result, 0.001);
    }
}