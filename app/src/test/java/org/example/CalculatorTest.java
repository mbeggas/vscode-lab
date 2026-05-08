package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    @Test
    public void testCalculateSumProductRatio() {
        Calculator calc = new Calculator();

        assertEquals(
                5.0 / 6.0,
                calc.calculateSumProductRatio(2, 3),
                0.001
        );
    }
}