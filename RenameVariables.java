// Before Refactoring
// الكود القديم كان يحتوي على أسماء غير واضحة للمتغيرات
// وكان من الصعب فهم الهدف من العمليات الحسابية

class Calculator {

    public double calc(double a, double b) {

        double x = a + b;
        double y = a * b;

        return x / y;
    }
}

// After Refactoring
// تم تحسين أسماء المتغيرات والـ method لتصبح واضحة
// أصبح الكود أسهل في القراءة والصيانة

public class RenameVariables {

    public double calculateSumProductRatio(
            double num1,
            double num2) {

        double sum = num1 + num2;
        double product = num1 * num2;

        return sum / product;
    }

    public static void main(String[] args) {

        RenameVariables r =
                new RenameVariables();

        System.out.println(
                r.calculateSumProductRatio(4, 2)
        );
    }
}