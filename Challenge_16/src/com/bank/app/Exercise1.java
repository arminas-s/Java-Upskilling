package com.bank.app;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
//Market day in Tartu
public class Exercise1 {
    static final String[] REQUESTS = {
            "2026-08-24", "2026-09-05", "2026-10-10", "2026-12-02", "2027-02-29", "05/09/2026"
    };

    public static boolean isMarketDay(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.WEDNESDAY || date.getDayOfWeek() == DayOfWeek.SATURDAY;
    }

    public static boolean isBakersFair(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY && date.getDayOfMonth() <= 7;
    }

    public static void main(String[] args) {

        for (String request : REQUESTS) {
            try {
                LocalDate date = LocalDate.parse(request);

                System.out.println(date + " " + date.getDayOfWeek() + " " + date.getMonth() + " -> market: " +
                        (isMarketDay(date) ? "yes" : "no") + ", bakers' fair: " + (isBakersFair(date) ? "yes" : "no"));

                System.out.println("days in this month: " + date.lengthOfMonth());

                if (!isMarketDay(date)) {
                    LocalDate nextMarket = date.plusDays(1);

                    while (!isMarketDay(nextMarket)) {
                        nextMarket = nextMarket.plusDays(1);
                    }

                    System.out.println("BONUS: next market day after " + date + " is " + nextMarket + " " +
                            nextMarket.getDayOfWeek());
                }

            } catch (DateTimeParseException e) {
                System.out.println(request + " -> not a date: " + e.getMessage());
            }
        }
    }
}