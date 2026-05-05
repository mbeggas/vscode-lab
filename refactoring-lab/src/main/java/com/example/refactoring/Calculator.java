package com.example.refactoring;

/**
 * Calculator class - Before Refactoring
 * This class has unclear variable and method names that need refactoring.
 */
public class Calculator {
    public double calc(double a, double b) {
        double x = a + b;
        double y = a * b;
        return x / y;
    }

    public void prtRes(double res) {
        System.out.println("Result: " + res);
    }
}
