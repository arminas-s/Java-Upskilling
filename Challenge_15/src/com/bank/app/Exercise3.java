package com.bank.app;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
//Tickets at the museum till
public class Exercise3 {
    enum Ticket {
        UNKNOWN(0, 0.00),
        CHILD(10, 3.00),
        STUDENT(20, 4.00),
        ADULT(30, 8.00),
        SENIOR(40, 6.00),
        FAMILY(50, 18.00);

        private final int code;
        private final double price;

        Ticket(int code, double price) {
            this.code = code;
            this.price = price;
        }

        public int code() {
            return code;
        }

        public double price() {
            return price;
        }

        @Override
        public String toString() {
            String lower = name().toLowerCase(Locale.ENGLISH);
            return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
        }

        public static Ticket fromText(String text) {
            String cleaned = text.strip();

            for (Ticket ticket : values()) {
                if (ticket.name().equalsIgnoreCase(cleaned)) {
                    return ticket;
                }
            }
            return UNKNOWN;
        }

        public static Ticket fromCode(int code) {
            for (Ticket ticket : values()) {
                if (ticket.code() == code) {
                    return ticket;
                }
            }
            return UNKNOWN;
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        System.out.println("=== Exercise 3: Tartu toy museum tickets ===");
        System.out.println("Price list");

        for (Ticket ticket : Ticket.values()) {
            System.out.printf("%-8s ordinal %d code %2d %6.2f EUR%n", ticket, ticket.ordinal(), ticket.code(),
                    ticket.price());
        }

        System.out.println();
        System.out.println("Today's log");

        List<String> log = new ArrayList<>();
        log.add("ADULT");
        log.add("child");
        log.add(" Student ");
        log.add("ADULT");
        log.add("pensioner");
        log.add("FAMILY");

        double takings = 0.0;
        int rejected = 0;

        for (String entry : log) {
            String cleaned = entry.strip();
            Ticket ticket = Ticket.fromText(entry);

            if (ticket == Ticket.UNKNOWN) {
                System.out.printf("%-10s -> not on the price list%n", cleaned);
                rejected++;
            } else {
                System.out.printf("%-10s -> %-7s %5.2f EUR%n", cleaned, ticket, ticket.price());
                takings += ticket.price();
            }
        }

        System.out.printf("Takings: %.2f EUR%n", takings);
        System.out.println("Rejected lines: " + rejected);

        try {
            System.out.println("valueOf(\"senior\") gave " + Ticket.valueOf("senior"));
        } catch (IllegalArgumentException e) {
            System.out.println("valueOf(\"senior\") failed: " + e.getMessage());
        }

        System.out.println("fromCode(40) is " + Ticket.fromCode(40));
        System.out.println("fromCode(99) is " + Ticket.fromCode(99));
        System.out.println();

        Ticket stored = Ticket.SENIOR;

        System.out.println("BONUS: store " + stored.name() + ", show " + stored);
        System.out.println("BONUS: valueOf(SENIOR.name()) == SENIOR is " + (Ticket.valueOf(Ticket.SENIOR.name())
                        == Ticket.SENIOR));
    }
}