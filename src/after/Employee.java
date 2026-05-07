abstract class Employee {
    abstract double calculateBonus();

    public static void main(String[] args) {
        Employee[] employees = { new Manager(), new Developer(), new Intern() };

        for (Employee emp : employees) {
            System.out.println(emp.getClass().getSimpleName()
                + " bonus: $" + emp.calculateBonus());
        }
    }
}

class Manager extends Employee {
    @Override
    double calculateBonus() { return 5000; }
}

class Developer extends Employee {
    @Override
    double calculateBonus() { return 3000; }
}

class Intern extends Employee {
    @Override
    double calculateBonus() { return 1000; }
}