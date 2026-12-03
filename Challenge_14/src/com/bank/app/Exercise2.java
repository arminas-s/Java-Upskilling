package com.bank.app;
import java.util.Iterator;
import java.util.LinkedList;
//A road trip ordered by distance
public class Exercise2 {
    public record Stop(String town, int km) {
        @Override
        public String toString() {
            return town + " (" + km + " km)";
        }
    }

    public static void addByDistance(LinkedList<Stop> route, Stop stop) {

        for (Stop current : route) {
            if (current.town().equalsIgnoreCase(stop.town())) {
                System.out.println("Already on the route: " + current.town());
                return;
            }
        }

        int index = 0;
        for (Stop current : route) {
            if (current.km() > stop.km()) {
                break;
            }
            index++;
        }

        route.add(index, stop);
    }

    public static void printLegs(LinkedList<Stop> route) {
        System.out.println("Route legs (extra km from the previous stop):");

        Stop previous = null;

        for (Stop current : route) {
            if (previous != null) {
                int extraKm = current.km() - previous.km();
                System.out.println(previous.town() + " -> " + current.town() + ": +" + extraKm + " km");
            }
            previous = current;
        }
    }

    public static void main(String[] args) {

        LinkedList<Stop> route = new LinkedList<>();

        addByDistance(route, new Stop("Tartu", 179));
        addByDistance(route, new Stop("Võru", 246));
        addByDistance(route, new Stop("Pärnu", 127));
        addByDistance(route, new Stop("Viljandi", 147));
        addByDistance(route, new Stop("Põlva", 224));
        addByDistance(route, new Stop("tartu", 179));

        route.addFirst(new Stop("Tallinn", 0));

        System.out.println();
        System.out.println("Route plan:");

        int counter = 1;
        for (Stop stop : route) {
            System.out.println(counter + ". " + stop);
            counter++;
        }

        System.out.println();
        printLegs(route);

        System.out.println();
        System.out.println("Start: " + route.peekFirst());
        System.out.println("End: " + route.peekLast());

        Stop dropped = route.pollLast();
        System.out.println("Trip shortened, dropping " + dropped);
        System.out.println("New final stop: " + route.peekLast());

        System.out.println();
        System.out.println("BONUS: the drive home");

        Iterator<Stop> reverse = route.descendingIterator();
        while (reverse.hasNext()) {
            System.out.println(reverse.next());
        }
    }
}