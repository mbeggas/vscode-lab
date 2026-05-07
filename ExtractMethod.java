// Before Refactoring
// method طويلة تقوم بعدة مهام
// الكود صعب القراءة وإعادة الاستخدام

class BeforeExtract {

    public void processOrder() {

        double total = 100 * 2;

        total = total * 0.9;

        System.out.println(total);
    }
}

// After Refactoring
// تم تقسيم الكود إلى methods صغيرة
// readability و maintainability أفضل

public class ExtractMethod {

    public void processOrder() {

        double total =
                calculateTotal(100, 2);

        total =
                applyDiscount(total);

        printResult(total);
    }

    private double calculateTotal(
            double price,
            int quantity) {

        return price * quantity;
    }

    private double applyDiscount(
            double total) {

        return total * 0.9;
    }

    private void printResult(double total) {

        System.out.println(total);
    }

    public static void main(String[] args) {

        ExtractMethod e =
                new ExtractMethod();

        e.processOrder();
    }
}