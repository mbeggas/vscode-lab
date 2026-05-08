package org.example;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class DiscountServiceTest {
    @Test
    public void testBelowThreshold() {
        Order order = new Order(new Customer("Bob", false, false), List.of(), 50.0);
        assertEquals(0.0, new DiscountService().calculateDiscount(order), 0.001);
    }
    @Test
    public void testPremium() {
        Order order = new Order(new Customer("Carol", false, true), List.of(), 200.0);
        assertEquals(0.2, new DiscountService().calculateDiscount(order), 0.001);
    }
    @Test
    public void testRegular() {
        Order order = new Order(new Customer("Dave", false, false), List.of(), 200.0);
        assertEquals(0.1, new DiscountService().calculateDiscount(order), 0.001);
    }
}