package com.bank.app;
import java.time.DayOfWeek;
import java.util.*;
//Two shop vans
public class ShopVans {
    public static void main(String[] args) {

        HashSet<String> aivar = new HashSet<>(Arrays.asList("bread", "butter", "coffee", "eggs", "milk", "sugar"));
        HashSet<String> tiina = new HashSet<>(Arrays.asList("bread", "cheese", "coffee", "fish", "flour", "milk"));

        System.out.println("Aivar's van: " + new TreeSet<>(aivar));
        System.out.println("Tiina's van: " + new TreeSet<>(tiina));

        Set<String> union = new HashSet<>(aivar);
        union.addAll(tiina);
        System.out.println("A or B: " + new TreeSet<>(union));

        Set<String> both = new HashSet<>(aivar);
        both.retainAll(tiina);
        System.out.println("A and B: " + new TreeSet<>(both));

        Set<String> aOnly = new HashSet<>(aivar);
        aOnly.removeAll(tiina);
        System.out.println("A - B: " + new TreeSet<>(aOnly));

        Set<String> exactlyOne = new HashSet<>(union);
        exactlyOne.removeAll(both);
        System.out.println("Exactly one: " + new TreeSet<>(exactlyOne));

        // Maie's list is best stored as a Set and it never changes, so Set.of() creates the immutable set.

        Set<String> maieList = Set.of("bread", "cheese", "eggs");

        System.out.println("Maie's list in Aivar's van? " + aivar.containsAll(maieList));
        System.out.println("Maie's list in Tiina's van? " + tiina.containsAll(maieList));
        System.out.println("Maie's list in A or B? " + union.containsAll(maieList));
        System.out.println("Aivar's van unchanged: " + new TreeSet<>(aivar));

        EnumSet<DayOfWeek> aivarDays = EnumSet.of(DayOfWeek.TUESDAY, DayOfWeek.FRIDAY);
        EnumSet<DayOfWeek> tiinaDays = EnumSet.of(DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY);

        EnumSet<DayOfWeek> comes = EnumSet.copyOf(aivarDays);
        comes.addAll(tiinaDays);

        System.out.println("A van comes: " + comes);

        EnumSet<DayOfWeek> bothCome = EnumSet.copyOf(aivarDays);
        bothCome.retainAll(tiinaDays);

        System.out.println("Both come: " + bothCome);

        EnumSet<DayOfWeek> noVanComes = EnumSet.complementOf(comes);

        System.out.println("No van comes: " + noVanComes);

        EnumMap<DayOfWeek, Integer> vansPerDay = new EnumMap<>(DayOfWeek.class);

        for (DayOfWeek day : aivarDays) {
            vansPerDay.put(day, vansPerDay.getOrDefault(day, 0) + 1);
        }

        for (DayOfWeek day : tiinaDays) {
            vansPerDay.put(day, vansPerDay.getOrDefault(day, 0) + 1);
        }

        System.out.println("Vans per day: " + vansPerDay);
        System.out.println("BONUS: " + exactlyOne.size() + " goods are sold by one van only");
    }
}