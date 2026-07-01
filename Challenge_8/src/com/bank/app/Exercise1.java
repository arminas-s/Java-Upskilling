package com.bank.app;
import java.math.BigDecimal;
//Bank statement formatter
public class Exercise1 {
    static void main() {
        String transactions = """
                2026-06-01;1500.00;Salary
                2026-06-03;-42.50;Grocery store
                2026-06-05;-9.90;Bus card top-up
                2026-06-10;-650.00;Rent
                2026-06-15;25.00;Refund
                """;

        BigDecimal openingBalance = new BigDecimal("500.00");
        BigDecimal balance = openingBalance;

        int transactionCount = 0;
        BigDecimal largestWithdrawal = BigDecimal.ZERO;

        System.out.println("Swedbank monthly statement");
        System.out.println("Account: EE38 2200 2210 2014 5685");
        System.out.println();
        System.out.printf("%-12s %-20s %12s %12s%n", "Date", "Description", "Amount", "Balance");
        System.out.println("-----------------------------------------------------------");

        for (String line : transactions.lines().toList()) {
            String[] parts = line.split(";");
            String date = parts[0];
            BigDecimal amount = new BigDecimal(parts[1]);
            String description = parts[2];
            balance = balance.add(amount);
            transactionCount++;

            if (amount.signum() < 0) {
                BigDecimal withdrawal = amount.abs();
                if (withdrawal.compareTo(largestWithdrawal) > 0) {
                    largestWithdrawal = withdrawal;
                }
            }

            System.out.printf("%-12s %-20s %12.2f %12.2f%n", date, description, amount, balance);
        }

        BigDecimal netChange = balance.subtract(openingBalance);

        System.out.println("-----------------------------------------------------------");
        System.out.printf("%-32s %26.2f%n", "Closing balance", balance);
        System.out.println();
        System.out.printf("Transactions      : %d%n", transactionCount);
        System.out.printf("Largest withdrawal: %.2f EUR%n", largestWithdrawal);
        System.out.printf("Net change        : %+,.2f EUR%n", netChange);
    }
}


