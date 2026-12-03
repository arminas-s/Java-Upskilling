package com.bank.app;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.DoublePredicate;
import java.util.function.DoubleFunction;
//The car park at the waterfall
public class JagalaParking {

    @FunctionalInterface
    interface FeeRule {
        double fee(double hours);
    }

    public static String stayLabel(double hours) {
        if (hours < 1) {
            return "short stay";
        } else if (hours < 3) {
            return "medium stay";
        } else {
            return "long stay";
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        FeeRule flatFee = _ -> 2.00;

        FeeRule hourlyFee = hours -> hours * 1.50;

        /* java.util.function.DoubleUnaryOperator has the same shape as FeeRule:
         * double applyAsDouble(double value)
         * If FeeRule is replaced:
         * FeeRule becomes DoubleUnaryOperator and calls to fee() becomes applyAsDouble().
         */

        Consumer<String> show = System.out::println;

        double[] stays = {0.5, 2.5, 6.0};

        Runnable board = () -> {
            for (double stay : stays) {
                show.accept(String.format("%.1f h: flat %.2f EUR, hourly %.2f EUR", stay, flatFee.fee(stay),
                        hourlyFee.fee(stay)));
            }
        };

        board.run();

        DoublePredicate overLimit = hours -> hours > 4;

        show.accept(String.format("%.1f h over the limit? %b", 4.0, overLimit.test(4.0)));
        show.accept(String.format("%.1f h over the limit? %b", 6.0, overLimit.test(6.0)));

        DoubleFunction<String> label = hours -> stayLabel(hours);

        for (double stay : stays) {
            show.accept(String.format("%.1f h: %s", stay, label.apply(stay)));
        }

        FeeRule openingDay = new FeeRule() {
            private int tickets = 0;

            @Override
            public double fee(double hours) {
                tickets++;
                return tickets % 3 == 0 ? 0.0 : 2.0;
            }
        };

        show.accept(String.format("opening day: %.2f %.2f %.2f EUR",
                openingDay.fee(stays[0]),
                openingDay.fee(stays[1]),
                openingDay.fee(stays[2])));

        /* If a lambda: the count is shared by all uses of the field. The anonymous class keeps own instance
         * field and state.
         */
        FeeRule firstHourFree =hours -> hours <= 1 ? 0.0 : (hours - 1) * 1.50;

        show.accept(String.format("BONUS: first hour free: %.2f %.2f %.2f EUR",
                firstHourFree.fee(stays[0]),
                firstHourFree.fee(stays[1]),
                firstHourFree.fee(stays[2])));
    }
}