// Before Refactoring
// if داخل if يجعل الكود متداخل وصعب القراءة

class OldDiscount {

    public double calculateDiscount(
            double total,
            boolean premium) {

        double discount = 0;

        if (total > 100) {

            if (premium) {

                discount = 0.2;

            } else {

                discount = 0.1;
            }
        }

        return discount;
    }
}

// After Refactoring
// تم استعمال Guard Clauses
// الكود أصبح أوضح وأقل تعقيد

public class GuardClauses {

    public double calculateDiscount(
            double total,
            boolean premium) {

        if (total <= 100) {
            return 0;
        }

        if (premium) {
            return 0.2;
        }

        return 0.1;
    }

    public static void main(String[] args) {

        GuardClauses g =
                new GuardClauses();

        System.out.println(
                g.calculateDiscount(200,true)
        );
    }
}