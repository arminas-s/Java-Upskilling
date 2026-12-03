package com.bank.app;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//A walking tour round Lake Tamula
class OldGuide {
    static List stops() {
        return Arrays.asList("Bus station", "St Catherine's", "Kreutzwald Museum", 12);
    }

    static List minutes() {
        return Arrays.asList(6, 4, 9, 14);
    }
}

public class TamulaTour {
    // "cannot select from a type variable"
    static <T> List<T> checked(List<?> src, Class<T> type) {
        List<T> result = new ArrayList<>();

        for (int i = 0; i < src.size(); i++) {
            Object value = src.get(i);

            if (!type.isInstance(value)) {
                throw new IllegalArgumentException("index " + i + " holds " + value);
            }

            result.add(type.cast(value));
        }
        return result;
    }

    @SafeVarargs
    static <T> ArrayList<T> loop(T... stops) {
        ArrayList<T> result = new ArrayList<>(Arrays.asList(stops));

        if (stops.length > 0) {
            result.add(stops[0]);
        }
        return result;
    }

    public static void main(String[] args) {

        System.out.println("Guide-book stops: " + OldGuide.stops());

        try {
            List<String> stops = checked(OldGuide.stops(), String.class);
            System.out.println(stops);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        List<Integer> minutes = checked(OldGuide.minutes(), Integer.class);

        int sum = 0;
        for (int m : minutes) {
            sum += m;
        }

        System.out.println("Minutes: " + minutes + " = " + sum + " min");

        List<String> tour = loop("Bus station", "St Catherine's", "Kreutzwald Museum", "Tamula beach");

        System.out.println("Tour: " + tour);
    }
    /*
    * Object last = stops.get(stops.size() - 1); - working
    * String bad = stops.get(stops.size() - 1); - ClassCastException
    * The read into String fails because last element is Int 12.
    */
}