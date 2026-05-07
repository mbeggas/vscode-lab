// Before Refactoring
// تكرار نفس الكود في عدة classes

class Dog {

    void eat() {
        System.out.println("Dog eating");
    }
}

class Cat {

    void eat() {
        System.out.println("Cat eating");
    }
}

// After Refactoring
// استعمال Inheritance لإزالة التكرار

abstract class Animal {

    void eat() {
        System.out.println(
                getClass().getSimpleName()
                        + " eating"
        );
    }
}

class Dog2 extends Animal {}

class Cat2 extends Animal {}

public class InheritanceExample {

    public static void main(String[] args) {

        Dog2 d = new Dog2();
        Cat2 c = new Cat2();

        d.eat();
        c.eat();
    }
}