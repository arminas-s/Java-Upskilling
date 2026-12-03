package com.bank.app;
//Card number formatter
public class Exercise2 {
    static void main() {
        String cardNumber = "4539 1488 0343 6467";
        String digits = cardNumber.replace(" ", "").replace("-", "");

        boolean digitsValid;

        if (digits.length() == 16) {
            digitsValid = true;
        } else {
            digitsValid = false;
        }

        System.out.println("Digits valid : " + digitsValid);

        StringBuilder groupedBuilder = new StringBuilder();

        for (int i = 0; i < digits.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                groupedBuilder.append(' ');
            }
            groupedBuilder.append(digits.charAt(i));
        }

        String grouped = groupedBuilder.toString();

        String masked = ("**** ".repeat(3) + digits.substring(12));

        int sum = 0;
        boolean doubleDigit = false;

        for (int i = digits.length() - 1; i >= 0; i--) {
            int digit = digits.charAt(i) - '0';

            if (doubleDigit) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
            doubleDigit = !doubleDigit;
        }

        boolean luhnValid = sum % 10 == 0;

        String network = switch (digits.charAt(0)) {
            case '4' -> "Visa";
            case '5' -> "Mastercard";
            case '3' -> "Amex";
            default  -> "Unknown";
        };

        System.out.println("Grouped      : " + grouped);
        System.out.println("Masked       : " + masked);
        System.out.println("Luhn valid   : " + luhnValid);
        System.out.println("Network      : " + network);
    }
}
