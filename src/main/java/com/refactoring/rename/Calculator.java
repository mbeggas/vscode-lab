package com.refactoring.rename;

/**
 * ✅ AFTER Refactoring: Rename Variables/Methods
 * تم إعادة تسمية المتغيرات والدوال لتكون واضحة وذات معنى
 */
public class Calculator {

    // ❌ قبل: public double calc(double a, double b)
    // ✅ بعد: اسم الدالة يوضح ما تفعله بالضبط
    public double calculateSumProductRatio(double num1, double num2) {
        double sum = num1 + num2;       // ❌ قبل: double x = a + b
        double product = num1 * num2;   // ❌ قبل: double y = a * b
        return sum / product;
    }

    // ❌ قبل: public void prtRes(double res)
    // ✅ بعد: اسم واضح يصف الوظيفة
    public void printResult(double result) {
        System.out.println("Result: " + result);
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        double result = calc.calculateSumProductRatio(4, 2);
        calc.printResult(result); // Output: Result: 1.5
    }
}
