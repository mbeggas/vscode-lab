package org.example;

import org.junit.Test;

public class PaymentProcessorTest {

    @Test
    public void testCreditCard() {
        PaymentProcessor processor = new PaymentProcessor();
        processor.setPaymentStrategy(new CreditCardPayment());
        processor.processPayment(100.0);
    }

    @Test
    public void testPayPal() {
        PaymentProcessor processor = new PaymentProcessor();
        processor.setPaymentStrategy(new PayPalPayment());
        processor.processPayment(50.0);
    }

    @Test
    public void testBitcoin() {
        PaymentProcessor processor = new PaymentProcessor();
        processor.setPaymentStrategy(new BitcoinPayment());
        processor.processPayment(200.0);
    }
}