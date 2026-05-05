package com.example.refactoring;

/**
 * Calculator class - After Refactoring
 * Renamed variables and methods for better clarity
 */
public class Calculator {
    public double calculateSumProductRatio(double num1, double num2) {
        double sum = num1 + num2;
        double product = num1 * num2;
        return sum / product;
    }

    public void printResult(double result) {
        System.out.println("Result: " + result);
    }
}
