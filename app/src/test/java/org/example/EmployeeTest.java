package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class EmployeeTest {

    @Test
    public void testManager() {
        Employee employee = new Manager();
        assertEquals(5000, employee.calculateBonus(), 0.001);
    }

    @Test
    public void testDeveloper() {
        Employee employee = new Developer();
        assertEquals(3000, employee.calculateBonus(), 0.001);
    }

    @Test
    public void testIntern() {
        Employee employee = new Intern();
        assertEquals(1000, employee.calculateBonus(), 0.001);
    }
}