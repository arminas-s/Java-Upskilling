package com.bank.app;
//An immutable RGB colour
public class Exercise1 {
    public record Rgb(int red, int green, int blue) {

        public Rgb {
            validate("red", red);
            validate("green", green);
            validate("blue", blue);
        }

        private static void validate(String channel, int value) {
            if (value < 0 || value > 255) {
                throw new IllegalArgumentException(channel + " channel out of range (0..255): " + value);
            }
        }

        public static Rgb gray(int level) {
            return new Rgb(level, level, level);
        }

        public int brightness() {
            return (red + green + blue) / 3;
        }

        public String toHex() {
            return String.format("#%02X%02X%02X", red, green, blue);
        }

        public boolean isGray() {
            return red == green && green == blue;
        }
    }
    static void main() {
        Rgb orange = new Rgb(255, 128, 0);
        Rgb teal = new Rgb(0, 128, 128);
        Rgb white = new Rgb(255, 255, 255);
        Rgb midGray = Rgb.gray(128);

        System.out.printf("%nOrange %s brightness=%d%n", orange.toHex(), orange.brightness());
        System.out.printf("Teal %s brightness=%d%n", teal.toHex(), teal.brightness());
        System.out.printf("White %s brightness=%d%n", white.toHex(), white.brightness());
        System.out.printf("Gray %s brightness=%d%n", midGray.toHex(), midGray.brightness());

        try {
            new Rgb(300, 0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid colour: " + e.getMessage());
        }

        System.out.println("BONUS: white.isGray() = " + white.isGray());
        System.out.println("BONUS: midGray.isGray() = " + midGray.isGray());
        System.out.println("BONUS: orange.isGray() = " + orange.isGray());
    }
}
