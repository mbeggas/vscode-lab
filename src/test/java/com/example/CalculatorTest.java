package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    void testCalculateRatio() {
        Calculator calc = new Calculator();
        double result = calc.calculateRatio(2, 3);
        assertEquals((2 + 3) / (2 * 3), result);
    }

    @Test
    void testDivideByZero() {
        Calculator calc = new Calculator();

        assertThrows(ArithmeticException.class, () -> {
            calc.calculateRatio(2, 0);
        });
    }
}