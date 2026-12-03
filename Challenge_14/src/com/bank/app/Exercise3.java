package com.bank.app;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
//Is the return trip a mirror?
public class Exercise3 {
    public static final String[] OUTBOUND = {
            "Tallinn", "Aegviidu", "Tapa", "Tamsalu", "Jõgeva", "Tartu"
    };

    public static final String[] EVENING = {
            "Tartu", "Jõgeva", "Tamsalu", "Tapa", "Aegviidu", "Tallinn"
    };

    public static final String[] NIGHT = {
            "Tartu", "Jõgeva", "Tapa", "Tamsalu", "Aegviidu", "Tallinn"
    };

    public static final String[] WEEKEND = {
            "Tartu", "Tamsalu", "Tapa", "Aegviidu", "Tallinn"
    };

    public static Deque<String> lineOf(String[] stops) {
        Deque<String> line = new ArrayDeque<>();

        for (String stop : stops) {
            line.addLast(stop);
        }

        return line;
    }

    public static String joined(Deque<String> line) {
        StringBuilder result = new StringBuilder();
        boolean first = true;

        for (String stop : line) {
            if (!first) {
                result.append(" -> ");
            }
            result.append(stop);
            first = false;
        }

        return result.toString();
    }

    public static String mirrorFault(Deque<String> outbound, Deque<String> announced) {

        if (outbound.size() != announced.size()) {
            return outbound.size() + " stops out, " + announced.size() + " stops back";
        }

        while (!outbound.isEmpty()) {
            String expected = outbound.pollFirst();
            String heard = announced.pollLast();

            if (!expected.equals(heard)) {
                return heard + " announced where " + expected + " was expected";
            }
        }

        return null;
    }

    public static void report(String service, String[] announced) {
        Deque<String> outbound = lineOf(OUTBOUND);
        Deque<String> returnLine = lineOf(announced);

        String fault = mirrorFault(outbound, returnLine);

        if (fault == null) {
            System.out.println(service + ": mirror image, all " + OUTBOUND.length + " stops match.");
        } else {
            System.out.println(service + ": not a mirror. " + fault + ".");
        }
    }

    public static void main(String[] args) {

        System.out.println("Outbound: " + joined(lineOf(OUTBOUND)));

        report("Evening service", EVENING);
        report("Night service", NIGHT);
        report("Weekend service", WEEKEND);

        Deque<String> readBack = new ArrayDeque<>();

        Iterator<String> iterator = lineOf(EVENING).descendingIterator();

        while (iterator.hasNext()) {
            readBack.addLast(iterator.next());
        }

        System.out.println("BONUS: evening service read back to front:");
        System.out.println("BONUS: " + joined(readBack));

        if (joined(readBack).equals(joined(lineOf(OUTBOUND)))) {
            System.out.println("BONUS: same as the outbound line.");
        }
    }
}