package com.bank.app;
import java.util.*;
import java.util.function.*;
//Cranberries from the bog
public class BerryPoint {

    record Slip(String card, String picker, String berry, double grams) {}

    static String lookUp(String card) {
        System.out.println("  (card register: " + card + ")");
        return card.equals("K-207") ? "Rein" : card.equals("K-131") ? "Malle" : "unknown";
    }

    static Function<Slip, String> stage(
            String reason,
            Predicate<Slip> rule,
            Function<Slip, String> next) {

        return slip -> rule.test(slip) ? next.apply(slip) : "rejected, " + reason;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        List<Slip> slips = List.of(
                new Slip("K-114", "Maie", "cranberry", 5350),
                new Slip("K-207", null, "lingonberry", 2160),
                new Slip("K-090", "Sulev", "blueberry", 3900),
                new Slip("", "Tiiu", "lingonberry", 2800),
                new Slip("K-131", null, "cranberry", 1250));

        Function<Double, Double> lessBucket = g -> g - 400.0;
        Function<Double, Double> toKg = g -> g / 1000.0;
        Function<Double, Double> netKg = toKg.compose(lessBucket);

        System.out.printf("5350 g on the scale: %.2f kg%n", netKg.apply(5350.0));
        System.out.printf("last year's order: %.2f kg%n", toKg.andThen(lessBucket).apply(5350.0));

        Predicate<Slip> hasCard =s -> !s.card().isBlank();
        Predicate<Slip> cranberry =s -> s.berry().equals("cranberry");
        Predicate<Slip> lingonberry =s -> s.berry().equals("lingonberry");
        Predicate<Slip> underKilo =s -> netKg.apply(s.grams()) < 1.0;
        Predicate<Slip> buys = cranberry.or(lingonberry);
        Predicate<Slip> enough = underKilo.negate();

        BiFunction<String, Double, Double> pay = (berry, kg) ->
                ("cranberry".equals(berry) ? 4.0 : 3.0) * kg;

        Function<Slip, String> accept = slip -> {
            double kg = netKg.apply(slip.grams());

            String picker = Objects.requireNonNullElseGet(slip.picker(), () -> lookUp(slip.card()));

            double euros = pay.apply(slip.berry(), kg);

            return String.format("accepted, %s, %.2f kg, %.2f EUR", picker, kg, euros);
        };

        Function<Slip, String> process = stage("no card", hasCard, stage("not a berry the point buys",
                buys, stage("under a kilo", enough, accept)));

        BiConsumer<Integer, String> report = (n, verdict) ->
                System.out.println("slip " + n + ": " + verdict);

        for (int i = 0; i < slips.size(); i++) {
            report.accept(i + 1, process.apply(slips.get(i)));
        }

        double acceptedToday = slips.stream()
                .filter(hasCard.and(buys).and(enough))
                .mapToDouble(s -> netKg.apply(s.grams()))
                .sum();

        System.out.printf("accepted today: %.2f kg%n", acceptedToday);

        /* K-131 is not looked up since its slip is rejected by the "under a kilo" stage before accept is reached.
         * Objects.requireNonNullElse(...) would evaluate its second argument and lookUp(card) would be called
         * when picker isn't null.
         */
    }
}