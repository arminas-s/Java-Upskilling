package com.bank.app;
import java.util.Locale;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//Tomorrow's electricity prices
public class Exercise2 {
    public static List<Integer> hoursAbove(List<Integer> prices, int limit) {
        List<Integer> hours = new ArrayList<>();

        for (int i = 0; i < prices.size(); i++) {
            if (prices.get(i) > limit) {
                hours.add(8 + i);
            }
        }

        return hours.isEmpty() ? Collections.emptyList() : hours;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        System.out.println("=== Exercise 2: Tomorrow's electricity prices ===");

        List<Integer> daytime = new ArrayList<>();
        Collections.addAll(daytime, 62, 78, 141, 96, 55, 48, 55, 87, 120);

        System.out.println("Hours 08-16: " + daytime);

        int cheapest = Collections.min(daytime);
        int dearest = Collections.max(daytime);

        int cheapestHour = 8 + daytime.indexOf(cheapest);
        int dearestHour = 8 + daytime.indexOf(dearest);

        System.out.printf("Cheapest: %d EUR/MWh at %02d:00%n", cheapest, cheapestHour);
        System.out.printf("Dearest: %d EUR/MWh at %02d:00%n", dearest, dearestHour);

        List<Integer> sortedCopy = new ArrayList<>(daytime);
        Collections.sort(sortedCopy);

        System.out.println("Sorted copy: " + sortedCopy);

        int median = sortedCopy.get(sortedCopy.size() / 2);
        System.out.println("Median: " + median + " EUR/MWh");

        System.out.println("Hour order kept: " + daytime);

        Collections.reverse(sortedCopy);
        System.out.println("Dearest first: " + sortedCopy);
        System.out.println("Hours at exactly 55: " + Collections.frequency(daytime, 55));

        List<Integer> twelveHour = new ArrayList<>(daytime);
        twelveHour.addAll(Collections.nCopies(3, 0));

        System.out.println("With three free hours: " + twelveHour);
        System.out.println("Hours above 100: " + hoursAbove(daytime, 100));
        System.out.println("Hours above 500: " + hoursAbove(daytime, 500));

        List<Integer> descending = new ArrayList<>(daytime);
        Collections.sort(descending, Collections.reverseOrder());

        System.out.println("BONUS: descending in one call: " + descending);
    }
}