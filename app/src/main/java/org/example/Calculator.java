public class Calculator {

    public double calculateSumProductRatio(double num1, double num2) {
        double sum = add(num1, num2);
        double product = multiply(num1, num2);
        return sum / product;
    }

    private double add(double a, double b) {
        return a + b;
    }

    private double multiply(double a, double b) {
        return a * b;
    }

    public void printResult(double result) {
        System.out.println("Result: " + result);
    }
}