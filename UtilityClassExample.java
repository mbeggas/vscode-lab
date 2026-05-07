// Before Refactoring
// تكرار نفس الدالة في أكثر من مكان

class A {

    int square(int n) {
        return n * n;
    }
}

class B {

    int square(int n) {
        return n * n;
    }
}

// After Refactoring
// إنشاء Utility Class

class MathUtils {

    static int square(int n) {
        return n * n;
    }
}

public class UtilityClassExample {

    public static void main(String[] args) {

        System.out.println(MathUtils.square(5));
    }
}