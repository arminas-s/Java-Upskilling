package com.bank.app;
//Estonian ID code validator
public class Exercise3 {
    static void main() {

        String code = "37605030299";
        System.out.println("Code: " + code);

        boolean validFormat = code.length() == 11;

        if (validFormat) {
            for (int i = 0; i < code.length(); i++) {
                if (!Character.isDigit(code.charAt(i))) {
                    validFormat = false;
                    break;
                }
            }
        }

        if (!validFormat) {
            System.out.println("Invalid personal ID code.");
            return;
        }

        int firstDigit = code.charAt(0) - '0';
        String gender = (firstDigit % 2 == 0) ? "female" : "male";

        int century = 0;
        switch (firstDigit) {
            case 1, 2 -> century = 1800;
            case 3, 4 -> century = 1900;
            case 5, 6 -> century = 2000;
        }

        int year = Integer.parseInt(code.substring(1, 3));
        int month = Integer.parseInt(code.substring(3, 5));
        int day = Integer.parseInt(code.substring(5, 7));
        int fullYear = century + year;

        boolean dateOk = month >= 1 && month <= 12 && day >= 1 && day <= 31;

        int age = 2026 - fullYear;

        int[] weights1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 1};
        int[] weights2 = {3, 4, 5, 6, 7, 8, 9, 1, 2, 3};

        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += (code.charAt(i) - '0') * weights1[i];
        }

        int checkDigit = sum % 11;

        if (checkDigit == 10) {
            sum = 0;

            for (int i = 0; i < 10; i++) {
                sum += (code.charAt(i) - '0') * weights2[i];
            }

            checkDigit = sum % 11;

            if (checkDigit == 10) {
                checkDigit = 0;
            }
        }

        int actualDigit = code.charAt(10) - '0';
        boolean checksumValid = checkDigit == actualDigit;

        System.out.println("  Gender   : " + gender);
        System.out.printf("  Born     : %02d.%02d.%04d%n", day, month, fullYear);
        System.out.println("  Date OK  : " + dateOk);
        System.out.println("  Age 2026 : " + age);
        System.out.println("  Checksum : " + (checksumValid ? "VALID" : "INVALID"));
    }
}

