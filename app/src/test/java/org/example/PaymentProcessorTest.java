package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentProcessorTest {
    @Test
    public void testCreditCard() {
        new PaymentProcessor().processPayment("CreditCard", 100.0);
    }
    @Test
    public void testPayPal() {
        new PaymentProcessor().processPayment("PayPal", 50.0);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testUnknown() {
        new PaymentProcessor().processPayment("Cash", 100.0);
    }
}