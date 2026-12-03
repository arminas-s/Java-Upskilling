package com.bank.app;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
//Ships waiting off Paldiski
public class PaldiskiPilot {

    enum Kind {
        FERRY, TANKER, CARGO
    }

    record Ship(String name, Kind kind, int quay, LocalTime arrival) {
        @Override
        public String toString() {
            return name;
        }
    }

    private static void printShip(Ship s) {
        System.out.printf("quay %d  %s  %-6s %s%n", s.quay(), s.arrival(), s.name(), s.kind());
    }

    public static void main(String[] args) {

        List<Ship> log = List.of(
                new Ship("Tiiu", Kind.TANKER, 1, LocalTime.of(5, 30)),
                new Ship("Linda", Kind.CARGO, 1, LocalTime.of(6, 20)),
                new Ship("Kaja", Kind.TANKER, 1, LocalTime.of(7, 15)),
                new Ship("Salme", Kind.CARGO, 2, LocalTime.of(4, 40)),
                new Ship("Aino", Kind.CARGO, 2, LocalTime.of(5, 50)),
                new Ship("Mare", Kind.FERRY, 3, LocalTime.of(6, 5)));

        ArrayList<Ship> byQuay = new ArrayList<>(log);

        byQuay.sort(Comparator.comparing(Ship::arrival));
        byQuay.sort(Comparator.comparingInt(Ship::quay));

        System.out.println("By quay:");
        for (Ship ship : byQuay) {
            printShip(ship);
        }

        // When 2 sorts swapped the list would show by arrival

        System.out.println();

        // Ships can be listed by name, quay, arrival...
        // Comparator is better since it is a specific view for the pilot serving...
        Comparator<Ship> pilotOrder = Comparator.comparing(Ship::kind).thenComparing(Ship::arrival);
        PriorityQueue<Ship> waiting = new PriorityQueue<>(pilotOrder);

        List<Ship> arrivals = List.of(
                new Ship("Ester", Kind.CARGO, 2, LocalTime.of(7, 50)),
                new Ship("Helmi", Kind.CARGO, 1, LocalTime.of(8, 5)),
                new Ship("Maali", Kind.TANKER, 1, LocalTime.of(8, 10)),
                new Ship("Juta", Kind.TANKER, 3, LocalTime.of(8, 20)),
                new Ship("Olga", Kind.CARGO, 2, LocalTime.of(8, 30)),
                new Ship("Leida", Kind.FERRY, 3, LocalTime.of(8, 40)));

        for (Ship ship : arrivals) {
            waiting.offer(ship);
        }

        System.out.println("Waiting: " + waiting);

        // Maali and Juta may appear in the different order than the one the pilot boarding

        System.out.println("Pilot boards:");
        while (!waiting.isEmpty()) {
            printShip(waiting.poll());
        }

        System.out.println();

        ArrayList<Ship> bonus = new ArrayList<>(log);
        bonus.sort(Comparator.comparingInt(Ship::quay));

        System.out.println("BONUS: by quay alone:");
        for (Ship ship : bonus) {
            printShip(ship);
        }
        // Quays 1 and 2 that lost their arrival order
    }
}