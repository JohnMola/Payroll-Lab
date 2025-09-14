package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    PayrollCalculator calculator = new PayrollCalculator();

    @Test
    void testGrossPayWithoutOvertime() {
        double hours = 30;
        double expected = hours * 16.78;
        double actual = calculator.calculateGrossPay(hours);
        assertEquals(expected, actual, 0.01);
    }

    @Test
    void testGrossPayWithOvertime() {
        double hours = 45;
        double expected = (40 * 16.78) + (5 * 16.78 * 1.5);
        double actual = calculator.calculateGrossPay(hours);
        assertEquals(expected, actual, 0.01);
    }

    @Test
    void testNetPayWithLessThan3Dependents() {
        double hours = 40;
        double gross = calculator.calculateGrossPay(hours);

        double socSec = gross * 0.06;
        double fedTax = gross * 0.14;
        double stateTax = gross * 0.05;
        double union = 10.00;
        double insurance = 15.00;

        double expected = gross - (socSec + fedTax + stateTax + union + insurance);
        double actual = calculator.calculateNetPay(gross, 2);

        assertEquals(expected, actual, 0.01);
    }

    @Test
    void testNetPayWith3OrMoreDependents() {
        double hours = 40;
        double gross = calculator.calculateGrossPay(hours);

        double socSec = gross * 0.06;
        double fedTax = gross * 0.14;
        double stateTax = gross * 0.05;
        double union = 10.00;
        double insurance = 35.00;

        double expected = gross - (socSec + fedTax + stateTax + union + insurance);
        double actual = calculator.calculateNetPay(gross, 4);

        assertEquals(expected, actual, 0.01);
    }
}
