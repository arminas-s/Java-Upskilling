package com.bank.app;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
//Reading the four method references
public class IbanForm {

    static class AuditLog {
        private final List<String> lines = new ArrayList<>();

        public void record(String line) {
            lines.add(line);
        }

        public int size() {
            return lines.size();
        }
    }

    static class Iban {
        private final String value;

        public Iban(String rawText) {
            this.value = rawText.replace(" ", "").toUpperCase();
        }

        @Override
        public String toString() {
            return value;
        }
    }

    public static void main(String[] args) {

        Function<String, String> strip = String::strip;
        System.out.println("unbound     strip('  EE38 ') = '" + strip.apply("  EE38 ") + "'");

        Function<String, Long> parseLong = Long::parseLong;
        System.out.println("static      parseLong('221020') = " + parseLong.apply("221020"));

        BiFunction<String, Integer, Character> charAt = String::charAt;
        System.out.println("unbound2    'EE382200'.charAt(2) = " + charAt.apply("EE382200", 2));

        AuditLog log = new AuditLog();
        Consumer<String> recorder = log::record;

        recorder.accept("Line 1");
        recorder.accept("Line 2");

        System.out.println("bound       log entries recorded = " + log.size());

        Function<String, Iban> makeIban = Iban::new;
        Iban iban = makeIban.apply("ee38 2200 2210 2014 5685");

        System.out.println("constructor makeIban('ee38 2200 2210 2014 5685') = " + iban);

        AuditLog firstLog = log;

        Supplier<AuditLog> newLog = AuditLog::new;
        log = newLog.get();

        recorder.accept("Line 3");

        System.out.println("bound       after log = newLog.get(): first log " + firstLog.size() + ", new log " +
                log.size());

        /* A bound method reference (firstLog::record) was used, so it is connected to the original AuditLog object
         * after reassignment.
         * Line -> log.record(line) won't compile because local variables captured by lambdas must be final
         */

        Iban home = makeIban.apply("EE471000001020145685");
        Supplier<String> homeText = home::toString;

        System.out.println("BONUS: bound Supplier home.toString() = " + homeText.get());
    }
}