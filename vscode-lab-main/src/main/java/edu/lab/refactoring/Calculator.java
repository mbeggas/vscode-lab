public class Calculator {
    public double calculateSumProductRatio(double numb1, double numb2) {
        double sum = numb1 + numb2;
        double product = numb1 * numb2;
        return sum / product;
    }

    public void printResult(double result) {
        System.out.println("Result: " + result);
    }
}
