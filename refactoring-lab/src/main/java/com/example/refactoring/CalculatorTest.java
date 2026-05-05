package com.example.refactoring;

public class CalculatorTest {
    public static void testCalcMethod() {
        Calculator calculator = new Calculator();
        // Test: (5 + 3) / (5 * 3) = 8 / 15 = 0.533...
        double result = calculator.calculateSumProductRatio(5, 3);
        double expected = 8.0 / 15.0;
        assert Math.abs(result - expected) < 0.001 : "Test failed: Expected " + expected + " but got " + result;
        System.out.println("✓ testCalcMethod passed");
    }

    public static void testCalcWithPositiveNumbers() {
        Calculator calculator = new Calculator();
        // Test: (2 + 2) / (2 * 2) = 4 / 4 = 1.0
        double result = calculator.calculateSumProductRatio(2, 2);
        double expected = 1.0;
        assert Math.abs(result - expected) < 0.001 : "Test failed: Expected " + expected + " but got " + result;
        System.out.println("✓ testCalcWithPositiveNumbers passed");
    }

    public static void testCalcWithDifferentNumbers() {
        Calculator calculator = new Calculator();
        // Test: (10 + 5) / (10 * 5) = 15 / 50 = 0.3
        double result = calculator.calculateSumProductRatio(10, 5);
        double expected = 0.3;
        assert Math.abs(result - expected) < 0.001 : "Test failed: Expected " + expected + " but got " + result;
        System.out.println("✓ testCalcWithDifferentNumbers passed");
    }

    public static void runAll() {
        System.out.println("Running CalculatorTest...");
        testCalcMethod();
        testCalcWithPositiveNumbers();
        testCalcWithDifferentNumbers();
        System.out.println("All CalculatorTest tests passed!\n");
    }
}
