// Before Refactoring
// if/else كثيرة حسب طريقة الدفع

class BeforePayment {

    public void pay(String type, double amount) {

        if (type.equals("Card")) {
            System.out.println("Card " + amount);
        } else if (type.equals("PayPal")) {
            System.out.println("PayPal " + amount);
        }
    }
}

// After Refactoring
// استعمال Strategy Pattern

interface PaymentStrategy {

    void pay(double amount);
}

class CardPayment implements PaymentStrategy {

    public void pay(double amount) {

        System.out.println("Card " + amount);
    }
}

class PayPalPayment implements PaymentStrategy {

    public void pay(double amount) {

        System.out.println("PayPal " + amount);
    }
}

class PaymentProcessor {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy s) {
        this.strategy = s;
    }

    public void process(double amount) {
        strategy.pay(amount);
    }
}

public class StrategyPattern {

    public static void main(String[] args) {

        PaymentProcessor p = new PaymentProcessor();

        p.setStrategy(new CardPayment());
        p.process(100);

        p.setStrategy(new PayPalPayment());
        p.process(50);
    }
}