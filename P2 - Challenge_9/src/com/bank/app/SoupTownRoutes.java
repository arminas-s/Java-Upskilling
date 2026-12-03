package com.bank.app;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Locale;
//Soup Town by bicycle
public class SoupTownRoutes {
    record Corner(int east, int north) {
        @Override
        public String toString() {
            return "(" + east + ", " + north + ")";
        }
    }

    private static final Corner DUG_UP = new Corner(2, 1);

    static long routeCalls;
    static long cachedCalls;
    static long feeRuns;

    static long routes(Corner corner) {
        routeCalls++;

        if (corner.equals(DUG_UP)) {
            return 0;
        }

        if (corner.east() == 0 || corner.north() == 0) {
            return 1;
        }

        return routes(new Corner(corner.east() - 1, corner.north())) +
                routes(new Corner(corner.east(), corner.north() - 1));
    }

    static long routesCached(Corner corner, HashMap<Corner, Long> cache) {
        cachedCalls++;

        if (corner.equals(DUG_UP)) {
            return 0;
        }

        if (corner.east() == 0 || corner.north() == 0) {
            return 1;
        }

        Long saved = cache.get(corner);
        if (saved != null) {
            return saved;
        }

        long count = routesCached(new Corner(corner.east() - 1, corner.north()), cache) +
                routesCached(new Corner(corner.east(), corner.north() - 1), cache);

        cache.put(corner, count);
        return count;
    }

    static int fee(Corner corner) {
        feeRuns++;
        return 200 + 50 * (corner.east() + corner.north());
    }

    static long routesVia(Corner corner, Map<Corner, Long> cache) {
        if (corner.equals(DUG_UP)) {
            return 0;
        }

        if (corner.east() == 0 || corner.north() == 0) {
            return 1;
        }

        return cache.computeIfAbsent(corner,c -> routesVia(new Corner(c.east() - 1, c.north()), cache) +
                routesVia(new Corner(c.east(), c.north() - 1), cache));
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        System.out.printf("%-12s %8s %12s %13s%n", "Door", "Routes", "Plain calls", "Cached calls");

        Corner door1 = new Corner(4, 3);

        routeCalls = 0;
        long routes1 = routes(door1);
        long plain1 = routeCalls;

        cachedCalls = 0;
        long cachedRoutes1 = routesCached(door1, new HashMap<>());
        long cached1 = cachedCalls;

        System.out.printf("%-12s %8d %12d %13d%n", door1, routes1, plain1, cached1);

        Corner door2 = new Corner(12, 10);

        routeCalls = 0;
        long routes2 = routes(door2);
        long plain2 = routeCalls;

        cachedCalls = 0;
        long cachedRoutes2 = routesCached(door2, new HashMap<>());
        long cached2 = cachedCalls;

        System.out.printf("%-12s %8d %12d %13d%n", door2, cachedRoutes2, plain2, cached2);

        System.out.println();

        LinkedHashMap<Corner, Integer> feeCache = new LinkedHashMap<>();

        Corner[] orders = {
                new Corner(1, 2),
                new Corner(4, 3),
                new Corner(1, 2),
                new Corner(6, 5),
                new Corner(4, 3),
                new Corner(1, 2)
        };

        feeRuns = 0;

        for (Corner order : orders) {
            int cents = feeCache.computeIfAbsent(order, SoupTownRoutes::fee);

            System.out.printf("Order to %s %.2f EUR%n", order, cents / 100.0);
        }

        System.out.printf("%d orders, fee ran %d times; cache in cents: %s%n", orders.length, feeRuns, feeCache);

        try {
            routesVia(new Corner(4, 3), new HashMap<>());
        } catch (ConcurrentModificationException e) {
            System.out.println();
            System.out.println("BONUS: routesVia(4, 3) throws " + e.getClass().getName());
        }
    }
}