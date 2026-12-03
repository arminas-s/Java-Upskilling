package com.bank.app;
import java.util.Locale;
//Berths in the crater town
public class HarbourBerths {

    public static class Booking {

        private final String name;
        private final double length;
        private final String flag;
        private final String note;
        private final Kind kind;

        private Booking(Builder builder) {
            this.name = builder.name;
            this.length = builder.length;
            this.flag = builder.flag;
            this.note = builder.note;
            this.kind = builder.kind;
        }

        public enum Kind {
            SAIL,
            MOTOR
        }

        public static class Builder {
            private final String name;
            private final double length;
            private String flag = "EE";
            private String note = null;
            private Kind kind = Kind.SAIL;

            public Builder(String name, double length) {
                this.name = name;
                this.length = length;
            }

            public Builder flag(String flag) {
                this.flag = flag;
                return this;
            }

            public Builder note(String note) {
                this.note = note;
                return this;
            }

            public Builder kind(Kind kind) {
                this.kind = kind;
                return this;
            }

            public Booking build() {
                if (name == null || name.isBlank()) {
                    throw new IllegalArgumentException("Boat name required");
                }

                if (length <= 0) {
                    throw new IllegalArgumentException("Length must be positive");
                }

                if (flag == null) {
                    throw new IllegalArgumentException("Flag required");
                }

                return new Booking(this);
            }
        }

        @Override
        public String toString() {
            String result = String.format("[%s] %s %.2f m %s", kind, name, length, flag);

            if (note != null && !note.isBlank()) {
                result += " " + note;
            }

            return result;
        }
    }

    public static void main(String[] args) {

        Locale.setDefault(Locale.ENGLISH);

        Booking full = new Booking.Builder("Merikotkas", 11.2)
                .flag("FI")
                .kind(Booking.Kind.MOTOR)
                .note("shore power")
                .build();

        Booking minimal = new Booking.Builder("Tuulelind", 8.4)
                .build();

        System.out.println(full);
        System.out.println(minimal);

        try {
            new Booking.Builder("", 10.0).build();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            new Booking.Builder("Bad Boat", -5.0).build();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}