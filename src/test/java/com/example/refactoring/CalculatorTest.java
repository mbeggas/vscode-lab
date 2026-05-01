package com.example.refactoring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void testCalcNormal() {
        Calculator c = new Calculator();
        double res = c.calculateRatio(2.0, 3.0);
        assertEquals(5.0 / 6.0, res, 1e-9);
    }

    @Test
    public void testCalcDivisionByZero() {
        Calculator c = new Calculator();
        double res = c.calculateRatio(2.0, 0.0);
        assertTrue(Double.isInfinite(res));
    }

    @Test
    public void testCalcNaN() {
        Calculator c = new Calculator();
        double res = c.calculateRatio(0.0, 0.0);
        assertTrue(Double.isNaN(res));
    }
}
