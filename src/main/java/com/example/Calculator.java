package com.example;

public class Calculator {

    public double calculateRatio(double firstNumber, double secondNumber) {
        double sum = firstNumber + secondNumber;
        double product = firstNumber * secondNumber;

        if (product == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return sum / product;
    }

    public void printResult(double result) {
        System.out.println("Result: " + result);
    }
}