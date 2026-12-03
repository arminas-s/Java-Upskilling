package com.bank.app;
import java.util.Locale;
//The hiking club's trail plan
public class Exercise3 {
    public static void main(String[] args) {
        /* Perakula - Aegviidu
             Day 1
               Perakula - Nova
               Nova - Riguldi
             Day 2
               Riguldi - Vintse
               Vintse - Keibu  */

        Locale.setDefault(Locale.ENGLISH);
        Stage day1 = new Stage(
                "Day 1",
                new Segment("Perakula - Nova", 12.4),
                new Segment("Nova - Riguldi", 9.8)
        );

        Stage day2 = new Stage(
                "Day 2",
                new Segment("Riguldi - Vintse", 14.2),
                new Segment("Vintse - Keibu", 7.6)
        );

        Stage week = new Stage(
                "Perakula - Aegviidu",
                day1,
                day2
        );

        week.print("");
        System.out.printf("Total: %.1f km%n", week.km());

        Stage week2 = new Stage(
                "Perakula - Aegviidu",
                day1,
                day2,
                new Detour(
                        "Korvemaa loop",
                        new Segment("Jussi lakes", 5.5)
                )
        );

        System.out.printf("BONUS: with the Korvemaa loop detour, %.1f km%n", week2.km());
    }
}

class TrailPart {
    private final String name;

    public TrailPart(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }

    public double km() {
        return 0.0;
    }

    public void print(String indent) {
        System.out.println(indent + name());
    }
}

class Segment extends TrailPart {
    private final double km;

    public Segment(String name, double km) {
        super(name);
        this.km = km;
    }

    @Override
    public double km() {
        return km;
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s%s %.1f km%n", indent, name(), km());
    }
}

class Stage extends TrailPart {
    private final TrailPart[] parts;

    public Stage(String name, TrailPart... parts) {
        super(name);
        this.parts = parts;
    }

    @Override
    public double km() {
        double total = 0.0;

        for (TrailPart part : parts) {
            total += part.km();
        }

        return total;
    }

    @Override
    public void print(String indent) {
        System.out.printf("%s%s %.1f km%n", indent, name(), km());

        for (TrailPart part : parts) {
            part.print(indent + "  ");
        }
    }
}

class Detour extends Stage {
    public Detour(String name, TrailPart... parts) {
        super(name, parts);
    }
}