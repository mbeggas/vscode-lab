package com.example.refactoring;

public class Calculator {
    public double calculateRatio(double a, double b) {
        double sum = a + b;
        double product = a * b;
        return sum / product;
    }

    public void printResult(double res) {
        System.out.println("Result: " + res);
    }
}
