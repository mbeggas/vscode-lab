// Before Refactoring
// كثرة if/else تجعل الكود صعب التوسعة

class OldEmployee {

    public double calculateBonus(String type) {

        if (type.equals("Manager")) {

            return 5000;

        } else if (type.equals("Developer")) {

            return 3000;
        }

        return 1000;
    }
}

// After Refactoring
// تم استعمال polymorphism
// كل class مسؤولة عن bonus الخاصة بها

abstract class Employee {

    abstract double calculateBonus();
}

class Manager extends Employee {

    double calculateBonus() {
        return 5000;
    }
}

class Developer extends Employee {

    double calculateBonus() {
        return 3000;
    }
}

public class PolymorphismExample {

    public static void main(String[] args) {

        Employee manager =
                new Manager();

        Employee developer =
                new Developer();

        System.out.println(
                manager.calculateBonus()
        );

        System.out.println(
                developer.calculateBonus()
        );
    }
}