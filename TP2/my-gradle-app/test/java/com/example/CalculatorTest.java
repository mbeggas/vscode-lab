package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void testCalculateSumProductRatio() {
        Calculator calc = new Calculator();

        double result = calc.calculateSumProductRatio(2, 3);

        assertEquals((2 + 3) / (2.0 * 3), result);
    }
}