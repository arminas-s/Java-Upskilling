package com.bank.app;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
//The kiosk at Kaali
public class KaaliKiosk {

    public static class Latest<T> {
        private final int capacity;
        private final List<T> entries;

        public Latest(int capacity) {
            this.capacity = capacity;
            this.entries = new ArrayList<>();
        }

        public void add(T value) {
            if (entries.size() >= capacity) {
                entries.remove(0);
            }
            entries.add(value);
        }

        public T newest() {
            if (entries.isEmpty()) {
                throw new NoSuchElementException();
            }
            return entries.get(entries.size() - 1);
        }

        public boolean holds(T value) {
            return entries.contains(value);
        }

        public Latest<T> adding(T value) {
            add(value);
            return this;
        }

        public static <T> Latest<T> fromArray(T[] array, int capacity) {
            Latest<T> latest = new Latest<>(capacity);
            for (T item : array) {
                latest.add(item);
            }
            return latest;
        }

        public static <T> Latest<T> ofCapacity(int capacity) {
            return new Latest<>(capacity);
        }

        @Override
        public String toString() {
            return entries.toString();
        }
    }

    public static void main(String[] args) {

        Latest<String> visitors = new Latest<>(3);
        visitors.add("Too much ice");
        visitors.add("Ice on every step");
        visitors.add("Ducks on the crater lake");
        visitors.add("Mihkel and Liis say hi");

        System.out.println("Visitors: " + visitors);
        System.out.println("Newest line: " + visitors.newest());

        Latest<Integer> gauge = new Latest<>(4);
        gauge.add(42);
        gauge.add(47);
        gauge.add(52);
        gauge.add(58);
        gauge.add(61);

        /*
        when gauge.add("high");
        javac error: incompatible types: String cannot be converted to Integer
        */

        System.out.println("Gauge, cm: " + gauge);
        System.out.println("Newest reading: " + gauge.newest() + " cm");

        String[] guestBook = {"Sander from Loksa", "The lake is frozen", "Helen and Rasmus"};

        Integer[] logger = {57, 60, 62, 63};

        Latest<String> paperBook = Latest.fromArray(guestBook, 3);
        Latest<Integer> loggerReadings = Latest.fromArray(logger, 4);

        System.out.println("From the paper book: " + paperBook);
        System.out.println("From the logger, cm: " + loggerReadings);

        Latest<Double> ice = Latest.<Double>ofCapacity(2).adding(18.5).adding(21.0);

        System.out.println("Ice on the lake, cm: " + ice);

        System.out.println("Gauge holds 61: " + gauge.holds(61) + ", holds 38: " + gauge.holds(38));
        /*
        public <T> boolean holds(T value)
        gauge.holds("61")
        answers false.
        */
    }
}