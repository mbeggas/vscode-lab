package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    @Test
    public void testCalc() {
        Calculator calc = new Calculator();
        assertEquals(5.0 / 6.0, calc.calculateSumProductRatio(3, 2), 0.001);
    }

    @Test
    public void testCalcAnotherCase() {
        Calculator calc = new Calculator();
        assertEquals(5.0 / 4.0, calc.calculateSumProductRatio(4, 1), 0.001);
    }
}
