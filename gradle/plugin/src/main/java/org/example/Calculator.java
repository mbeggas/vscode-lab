package org.example;

import org.apache.commons.lang3.StringUtils;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    // TODO Part
    public int subtract(int a, int b) {
        return a - b;
    }

    // TODO Part
    public int divide(int a, int b) {

        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return a / b;
    }

    // TODO Part
    public String reverseString(String text) {
        return StringUtils.reverse(text);
    }
}