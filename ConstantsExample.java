// Before Refactoring
// Magic number غير واضح

class BeforeConst {

    double tax(double amount) {

        return amount + (amount * 0.19);
    }
}

// After Refactoring
// استبدال Magic Number بـ Constant

public class ConstantsExample {

    private static final double TAX_RATE = 0.19;

    double tax(double amount) {

        return amount + (amount * TAX_RATE);
    }

    public static void main(String[] args) {

        ConstantsExample c = new ConstantsExample();

        System.out.println(c.tax(100));
    }
}