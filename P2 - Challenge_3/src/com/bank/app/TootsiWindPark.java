package com.bank.app;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
//A morning at Sopi-Tootsi
public class TootsiWindPark {

    static class Readings<N extends Number> {
        private final List<N> readings = new ArrayList<>();

        public void add(N value) {
            readings.add(value);
        }

        public int countAtLeast(double limit) {
            int count = 0;
            for (N value : readings) {
                if (value.doubleValue() >= limit) {
                    count++;
                }
            }
            return count;
        }

        public double spread() {
            if (readings.isEmpty()) {
                throw new NoSuchElementException("no readings to compare");
            }

            double min = readings.get(0).doubleValue();
            double max = min;

            for (N value : readings) {
                double d = value.doubleValue();
                if (d < min) {
                    min = d;
                }
                if (d > max) {
                    max = d;
                }
            }
            return max - min;
        }

        @Override
        public String toString() {
            return readings.toString();
        }
    }
    /*
    Number allows calling doubleValue() while Comparable<T> allows sorting and comparing values
    Number comes first towards interface bounds
    */
    public static <T extends Number & Comparable<T>> double median(List<T> values) {
        List<T> sorted = new ArrayList<>(values);
        Collections.sort(sorted);

        int n = sorted.size();

        if (n % 2 == 1) {
            return sorted.get(n / 2).doubleValue();
        }
        return (sorted.get(n / 2 - 1).doubleValue() + sorted.get(n / 2).doubleValue()) / 2.0;
    }

    public static void main(String[] args) {

        Readings<Double> wind = new Readings<>();
        wind.add(7.9);
        wind.add(9.4);
        wind.add(11.8);
        wind.add(13.6);
        wind.add(12.2);
        wind.add(10.5);

        Readings<Integer> turbines = new Readings<>();
        turbines.add(38);
        turbines.add(38);
        turbines.add(36);
        turbines.add(37);
        turbines.add(38);
        turbines.add(34);

        Readings<Long> meter = new Readings<>();
        meter.add(1041206517L);
        meter.add(1041304929L);
        meter.add(1041445965L);
        meter.add(1041633485L);
        meter.add(1041836603L);
        meter.add(1041998607L);

        System.out.println("Wind, m/s: " + wind);
        System.out.printf("  spread %.1f m/s; hours at 12 m/s or more: %d%n", wind.spread(),
                wind.countAtLeast(12));
        System.out.println("Turbines turning: " + turbines);
        System.out.printf("  spread %.0f; hours with all 38 turning: %d%n", turbines.spread(),
                turbines.countAtLeast(38));
        System.out.println("Meter: " + meter);
        System.out.printf("  energy from 6:00 to 11:00: %.0f kWh%n", meter.spread());

        try {
            Readings<Double> empty = new Readings<>();
            System.out.println(empty.spread());
        } catch (NoSuchElementException e) {
            System.out.println("Empty: " + e.getMessage());
        }

        List<Double> windValues = List.of(7.9, 9.4, 11.8, 13.6, 12.2, 10.5);
        List<Integer> turbineValues = List.of(38, 38, 36, 37, 38, 34);

        System.out.printf("Median wind %.2f m/s, median turbines turning %.1f%n", median(windValues),
                median(turbineValues));
    }
    /* Errors:
    Readings<String>: type argument String is not within bounds of type-variable N
    Readings<int>: unexpected type, required: reference, found: int
    */
}