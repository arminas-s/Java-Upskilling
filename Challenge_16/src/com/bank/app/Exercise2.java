package com.bank.app;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
//A connection through Amsterdam
public class Exercise2 {
    static final ZoneId TALLINN = ZoneId.of("Europe/Tallinn");
    static final ZoneId AMSTERDAM = ZoneId.of("Europe/Amsterdam");
    static final ZoneId TORONTO = ZoneId.of("America/Toronto");

    record Leg(String from, String to, ZonedDateTime departure, ZonedDateTime arrival) {}

    static String human(Duration d) {
        long hours = d.toHours();
        long minutes = d.toMinutesPart();
        return hours + "h " + minutes + "m";
    }

    static Duration elapsed(Leg leg) {
        return Duration.between(leg.departure(), leg.arrival());
    }

    static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH);

    static void printLeg(Leg leg) {
        System.out.println(leg.from() + " -> " + leg.to());
        System.out.println("  departs " + leg.departure().format(FMT) + " " + leg.departure().getZone());
        System.out.println("  arrives " + leg.arrival().format(FMT) + " " + leg.arrival().getZone());
        System.out.println(" in the air " + human(elapsed(leg)));
    }

    public static void main(String[] args) {

        LocalDateTime leg1DepartureWall = LocalDateTime.of(2026, 9, 14, 6, 20);
        LocalDateTime leg1ArrivalWall = LocalDateTime.of(2026, 9, 14, 8, 5);
        LocalDateTime leg2DepartureWall = LocalDateTime.of(2026, 9, 14, 13, 25);
        LocalDateTime leg2ArrivalWall = LocalDateTime.of(2026, 9, 14, 15, 40);

        Leg leg1 = new Leg("Tallinn","Amsterdam", ZonedDateTime.of(leg1DepartureWall, TALLINN),
                ZonedDateTime.of(leg1ArrivalWall, AMSTERDAM));

        Leg leg2 = new Leg("Amsterdam","Toronto", ZonedDateTime.of(leg2DepartureWall, AMSTERDAM),
                ZonedDateTime.of(leg2ArrivalWall, TORONTO));

        printLeg(leg1);
        printLeg(leg2);

        System.out.println();

        Duration layover = Duration.between(leg1.arrival(), leg2.departure());
        Duration wholeJourney = Duration.between(leg1.departure(), leg2.arrival());

        System.out.println("Layover in Amsterdam: " + human(layover));
        System.out.printf("%-22s%s%n", "Whole journey:", human(wholeJourney));
        System.out.println();
        System.out.println("Landing on the Tallinn clock: " + leg2.arrival().withZoneSameInstant(TALLINN));

        Instant takeOffInstant = leg1.departure().toInstant();

        System.out.println("Take-off as a log would store it: " + takeOffInstant);
        System.out.println("An Instant names one moment, so every clock on Earth agrees on it.");
        System.out.println();

        Duration leg1Wall = Duration.between(leg1DepartureWall, leg1ArrivalWall);
        Duration leg2Wall = Duration.between(leg2DepartureWall, leg2ArrivalWall);

        System.out.println("BONUS: leg 1 by wall clock alone " + human(leg1Wall) + ", really " + human(elapsed(leg1)));
        System.out.println("BONUS: leg 2 by wall clock alone " + human(leg2Wall) + ", really " + human(elapsed(leg2)));
    }
}