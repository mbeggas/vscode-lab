package com.example;

public class Calculator {

    // BEFORE (kept for reference if needed)
    // public double calc(double a, double b) { ... }

    // AFTER REFACTOR
    public double calculateSumProductRatio(double num1, double num2) {
        double sum = num1 + num2;
        double product = num1 * num2;
        return sum / product;
    }

    public void printResult(double result) {
        System.out.println("Result: " + result);
    }
}