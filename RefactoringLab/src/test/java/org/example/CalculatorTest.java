package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void testSumOverProductWithPositiveNumbers() {
        double result = calculator.sumOverProduct(2, 4);
        assertEquals((2.0 + 4.0) / (2.0 * 4.0), result, 0.001);
    }

    @Test
    void testSumOverProductWithNegativeNumbers() {
        double result = calculator.sumOverProduct(-2, -4);
        assertEquals((-2.0 + -4.0) / (-2.0 * -4.0), result, 0.001);
    }

    @Test
    void testSumOverProductWhenProductIsZero() {
        double result = calculator.sumOverProduct(0, 5);
        assertEquals(Double.POSITIVE_INFINITY, result);
    }

    @Test
    void testSumOverProductWhenBothZero() {
        double result = calculator.sumOverProduct(0, 0);
        assertTrue(Double.isNaN(result));
    }
}
