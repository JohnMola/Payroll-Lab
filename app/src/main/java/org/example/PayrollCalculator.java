package org.example;

import java.util.Scanner;
import java.text.DecimalFormat;

public class PayrollCalculator {
    private static final double HOURLY_RATE = 16.78;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    private static final double SOCIAL_SECURITY_TAX = 0.06;
    private static final double FEDERAL_TAX = 0.14;
    private static final double STATE_TAX = 0.05;

    private static final double UNION_DUES = 10.00;
    private static final double INSURANCE_LESS_THAN_3 = 15.00;
    private static final double INSURANCE_3_OR_MORE = 35.00;

    public void run() {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat money = new DecimalFormat("$ ###0.00");

        System.out.println("Welcome to the Payroll Program!\n");

        System.out.print("How many hours did you work this week? ");
        double hoursWorked = scanner.nextDouble();

        System.out.print("How many children do you have? ");
        int dependents = scanner.nextInt();

        double grossPay = calculateGrossPay(hoursWorked);

        double socialSecurity = grossPay * SOCIAL_SECURITY_TAX;
        double federalTax = grossPay * FEDERAL_TAX;
        double stateTax = grossPay * STATE_TAX;
        double union = UNION_DUES;
        double insurance = (dependents >= 3) ? INSURANCE_3_OR_MORE : INSURANCE_LESS_THAN_3;

        double netPay = grossPay - (socialSecurity + federalTax + stateTax + union + insurance);

        System.out.println("\nPayroll Stub:\n");

        System.out.printf("   Hours:   %.2f%n", hoursWorked);
        System.out.printf("    Rate:   %.2f $/hr%n", HOURLY_RATE);
        System.out.println("   Gross:   " + money.format(grossPay) + "\n");

        System.out.println("  SocSec:   " + money.format(socialSecurity));
        System.out.println("  FedTax:   " + money.format(federalTax));
        System.out.println("   StTax:   " + money.format(stateTax));
        System.out.println("   Union:   " + money.format(union));
        System.out.println("     Ins:   " + money.format(insurance) + "\n");

        System.out.println("     Net:   " + money.format(netPay) + "\n");

        System.out.println("Thank you for using the Payroll Program!");
        scanner.close();
    }

    public double calculateGrossPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            return hoursWorked * HOURLY_RATE;
        } else {
            double overtimeHours = hoursWorked - 40;
            return (40 * HOURLY_RATE) + (overtimeHours * HOURLY_RATE * OVERTIME_MULTIPLIER);
        }
    }
    
    public double calculateNetPay(double grossPay, int dependents) {
        double socialSecurity = grossPay * SOCIAL_SECURITY_TAX;
        double federalTax = grossPay * FEDERAL_TAX;
        double stateTax = grossPay * STATE_TAX;
        double union = UNION_DUES;
        double insurance = (dependents >= 3) ? INSURANCE_3_OR_MORE : INSURANCE_LESS_THAN_3;

        return grossPay - (socialSecurity + federalTax + stateTax + union + insurance);
    }
}
