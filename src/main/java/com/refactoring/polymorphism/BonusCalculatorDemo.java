package com.refactoring.polymorphism;

/**
 * ✅ AFTER Refactoring: Replace Conditional with Polymorphism
 *
 * ❌ قبل: if (type.equals("Manager")) return 5000;
 *         else if (type.equals("Developer")) return 3000; ...
 *
 * ✅ بعد: كل نوع موظف يحسب مكافأته بنفسه
 * هذا يطبق Open/Closed Principle:
 * الكود مفتوح للتوسعة (إضافة نوع جديد)
 * ومغلق للتعديل (لا تمس الكلاسات الأخرى)
 */

abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    // كل نوع موظف يُطبّق هذه الدالة بطريقته الخاصة
    public abstract double calculateBonus();

    public String getName() { return name; }
}

class Manager extends Employee {
    public Manager(String name) { super(name); }

    @Override
    public double calculateBonus() { return 5000; }
}

class Developer extends Employee {
    public Developer(String name) { super(name); }

    @Override
    public double calculateBonus() { return 3000; }
}

class Intern extends Employee {
    public Intern(String name) { super(name); }

    @Override
    public double calculateBonus() { return 1000; }
}

// ─── Main ─────────────────────────────────────────────────────────

public class BonusCalculatorDemo {
    public static void main(String[] args) {
        Employee[] employees = {
            new Manager("Sara"),
            new Developer("Khalid"),
            new Intern("Reem")
        };

        for (Employee emp : employees) {
            System.out.printf("%s's bonus: $%.2f%n",
                emp.getName(), emp.calculateBonus());
        }
    }
}
