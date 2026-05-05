package com.example.refactoring;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Refactoring Lab - Before Refactoring ===\n");
        
        // Run tests
        CalculatorTest.runAll();
        OrderProcessorTest.runAll();
        
        System.out.println("=== All tests passed! ===");
    }
}
