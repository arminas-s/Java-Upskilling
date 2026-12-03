package com.bank.app;
import java.util.List;
import java.util.Locale;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;
//The pond book of a trout farm
public class PondBook {

    record Operation(String name, BiPredicate<Double, Double> rule, BinaryOperator<Double> update) {
    }

    record Entry(String command, double amount) {
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        List<Entry> tape = List.of(
                new Entry("STOCK", 100.0),
                new Entry("CATCH", 30.0),
                new Entry("CATCH", 999.0),
                new Entry("GROW", 2.0)
        );

        List<Operation> operations = List.of(
                new Operation("STOCK",
                        (stock, amount) -> amount >= 0.0,
                        (stock, amount) -> amount),

                new Operation("CATCH",
                        (stock, amount) -> amount > 0.0 && amount <= stock,
                        (stock, amount) -> stock - amount),

                new Operation("GROW",
                        (stock, amount) -> amount >= 0.0,
                        (stock, amount) -> stock * (1.0 + amount / 100.0))
        );

        UnaryOperator<String> normalize =s -> s.trim().toUpperCase(Locale.ENGLISH);

        double stock = 0.0;

        for (Entry entry : tape) {

            String command = normalize.apply(entry.command());

            Operation operation = operations.stream()
                    .filter(op -> op.name().equals(command))
                    .findFirst()
                    .orElse(null);

            if (operation != null && operation.rule().test(stock, entry.amount())) {

                stock = operation.update().apply(stock, entry.amount());

                System.out.printf("%-5s %6.2f -> pond %.2f kg%n", command, entry.amount(), stock);
            } else {

                System.out.printf("%-5s %6.2f -> rejected (not enough fish), pond %.2f kg%n", command, entry.amount(),
                        stock);
            }
        }

        System.out.printf("pond at the end: %.2f kg%n", stock);

        /* Second CATCH rule:
         * Predicate<Double> catchRule = amount -> amount > 0 && amount <= stock;
         * javac: "Local variable stock defined in an enclosing scope must be final or effectively final"
         */

        /* One-element array:
         * double[] stockRef = {0.0};
         * Lambda reads and modifies stockRef[0].
         * The cost is an array - stockRef[0] instead of stock which is less clear since the mutable state is hidden
         * inside a wrapper object.
         */
    }
}