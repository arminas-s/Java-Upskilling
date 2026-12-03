package com.bank.app;
import java.util.ArrayList;
import java.util.List;
//The village route at Altja
public class VillageRoute {

    public record Stop(String name, int minutes) {
        @Override
        public String toString() {
            return name + ", " + minutes + " min";
        }
    }

    public static class Route {
        private final String name;
        private final List<Stop> stops = new ArrayList<>();

        public Route(String name) {
            this.name = name;
        }

        public void add(Stop stop) {
            stops.add(stop);
        }

        public int size() {
            return stops.size();
        }

        public void addAll(Route other) {
            stops.addAll(other.stops);
        }

        public class Walk {
            private final String guide;
            private static int count = 0;

            public Walk(String guide) {
                this.guide = guide;
                count++;
            }

            public void print() {
                System.out.println(guide + " on the " + name + ":");
                int total = 0;

                for (Stop stop : stops) {
                    System.out.println("  " + stop);
                    total += stop.minutes();
                }

                System.out.println("  " + total + " min in all");
            }

            public Route route() {
                return Route.this;
            }

            public static int count() {
                return count;
            }
        }
    }

    public static void main(String[] args) {
        Route day = new Route("day route");
        day.add(new Stop("net sheds", 15));
        day.add(new Stop("village swing", 10));
        day.add(new Stop("fishermen's hut", 20));

        Route.Walk kertu = day.new Walk("Kertu");
        kertu.print();

        Route evening = new Route("evening route");
        evening.add(new Stop("tavern", 30));
        evening.add(new Stop("harbour", 10));

        day.addAll(evening);

        System.out.println("After addAll: " + kertu.route().size() + " stops");
        kertu.print();

        Route.Walk priit = evening.new Walk("Priit");

        System.out.println("Walks handed out: " + Route.Walk.count());
    }
}