package com.bank.app;
import java.util.Locale;
//The washing machine dial
public class Exercise1 {
    enum Programme {
        COTTON("Cotton", 60, 150),
        SYNTHETICS("Synthetics", 40, 90),
        WOOL("Wool", 30, 45),
        QUICK("Quick wash", 30, 15),
        ECO("Eco 40-60", 40, 210);

        private final String label;
        private final int degrees;
        private final int minutes;

        Programme(String label, int degrees, int minutes) {
            this.label = label;
            this.degrees = degrees;
            this.minutes = minutes;
        }

        public String label() {
            return label;
        }

        public int degrees() {
            return degrees;
        }

        public int minutes() {
            return minutes;
        }

        public String bestFor() {
            return switch (this) {
                case COTTON -> "towels and bedding";
                case SYNTHETICS -> "shirts and sportswear";
                case WOOL -> "jumpers and scarves";
                case QUICK -> "lightly worn everyday clothes";
                case ECO -> "a full load with no hurry";
            };
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        System.out.println("=== Exercise 1: The washing machine dial ===");

        for (Programme programme : Programme.values()) {
            System.out.printf("%-12s %3d C %4d min %s%n", programme.label(), programme.degrees(), programme.minutes(),
                    programme.bestFor());
        }

        int delicateCount = 0;
        for (Programme programme : Programme.values()) {
            if (programme.degrees() <= 30) {
                delicateCount++;
            }
        }
        System.out.println("Delicate programmes: " + delicateCount);

        int totalMinutes = 0;
        for (Programme programme : Programme.values()) {
            totalMinutes += programme.minutes();
        }
        System.out.println("BONUS: whole dial back to back: " + totalMinutes + " min");
    }
}