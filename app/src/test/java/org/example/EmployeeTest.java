package org.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class EmployeeTest {
    @Test
    public void testManager() {
        Employee emp = new Employee();
        assertEquals(5000, emp.calculateBonus("Manager"), 0.001);
    }
    @Test
    public void testDeveloper() {
        Employee emp = new Employee();
        assertEquals(3000, emp.calculateBonus("Developer"), 0.001);
    }
    @Test
    public void testIntern() {
        Employee emp = new Employee();
        assertEquals(1000, emp.calculateBonus("Intern"), 0.001);
    }
}