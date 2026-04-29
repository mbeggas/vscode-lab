package com.refactoring.strategy;

/**
 * ✅ AFTER Refactoring: Strategy Pattern + Guard Clauses
 */

// ─── Strategy Pattern: معالجة الدفع ──────────────────────────────

interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("💳 Processing credit card payment of $%.2f%n", amount);
    }
}

class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("🅿️  Processing PayPal payment of $%.2f%n", amount);
    }
}

class BitcoinPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.printf("₿  Processing Bitcoin payment of $%.2f%n", amount);
    }
}

class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment(double amount) {
        // Guard Clause: تحقق مبكر قبل المتابعة
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment strategy not set!");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        paymentStrategy.pay(amount);
    }
}

// ─── Guard Clauses: حساب الخصم ────────────────────────────────────

class Order {
    private double totalAmount;
    private boolean premiumCustomer;

    public Order(double totalAmount, boolean premiumCustomer) {
        this.totalAmount = totalAmount;
        this.premiumCustomer = premiumCustomer;
    }

    public double getTotalAmount()    { return totalAmount; }
    public boolean isPremiumCustomer() { return premiumCustomer; }
}

class DiscountService {

    // ❌ قبل: if متداخلة
    // ✅ بعد: Guard Clauses — نعود مبكراً للحالات الخاصة
    public double calculateDiscount(Order order) {
        if (order.getTotalAmount() <= 100) {
            return 0.0; // لا خصم للطلبات أقل من $100
        }
        if (order.isPremiumCustomer()) {
            return 0.2; // خصم 20% للعملاء المميزين
        }
        return 0.1; // خصم 10% للعملاء العاديين
    }
}

// ─── Main ─────────────────────────────────────────────────────────

public class PaymentDemo {
    public static void main(String[] args) {
        // Strategy Pattern
        PaymentProcessor processor = new PaymentProcessor();

        processor.setPaymentStrategy(new CreditCardPayment());
        processor.processPayment(100.0);

        processor.setPaymentStrategy(new PayPalPayment());
        processor.processPayment(50.0);

        processor.setPaymentStrategy(new BitcoinPayment());
        processor.processPayment(200.0);

        System.out.println();

        // Guard Clauses
        DiscountService discountService = new DiscountService();
        System.out.println("Discount (order $50):            " + discountService.calculateDiscount(new Order(50, false)));
        System.out.println("Discount (order $200, regular):  " + discountService.calculateDiscount(new Order(200, false)));
        System.out.println("Discount (order $200, premium):  " + discountService.calculateDiscount(new Order(200, true)));
    }
}
