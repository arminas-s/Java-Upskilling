package com.bank.app;
//The sauna club's Saturday round
public class Exercise2 {
    public static void main(String[] args) {
        Sauna[] yard = {
                new ElectricSauna("Rannasaun", 8),
                new WoodSauna("Metsasaun", 6, 12),
                new SmokeSauna("Vanaisa saun", 4)
        };

        round(yard);

        Sauna one = yard[2];
        int first = one.heatUpMinutes();

        one = yard[0];
        int second = one.heatUpMinutes();

        System.out.println("One variable, two objects: " + first + " min then " + second + " min");
        System.out.println("BONUS:");

        Sauna[] widerYard = {
                yard[0],
                yard[1],
                yard[2],
                new InfraredSauna("Panelsaun", 3)
        };

        round(widerYard);
    }

    public static void round(Sauna[] yard) {
        int total = 0;

        for (var sauna : yard) {
            sauna.prepare();

            System.out.printf("%-14s %2d seats %4d min%n", sauna.name(), sauna.seats(), sauna.heatUpMinutes());

            total += sauna.heatUpMinutes();
        }

        System.out.println("Total heating: " + total + " min");
    }
}

class Sauna {

    private final String name;
    private final int seats;

    public Sauna(String name, int seats) {
        this.name = name;
        this.seats = seats;
    }

    public String name() {
        return name;
    }

    public int seats() {
        return seats;
    }

    public int heatUpMinutes() {
        return 45;
    }

    public void prepare() {
        System.out.println(name + ": nothing to prepare");
    }
}

class ElectricSauna extends Sauna {

    public ElectricSauna(String name, int seats) {
        super(name, seats);
    }

    @Override
    public int heatUpMinutes() {
        return 40;
    }

    @Override
    public void prepare() {
        System.out.println(name() + ": switches the heater on");
    }
}

class SmokeSauna extends Sauna {

    public SmokeSauna(String name, int seats) {
        super(name, seats);
    }

    @Override
    public int heatUpMinutes() {
        return 300;
    }

    @Override
    public void prepare() {
        System.out.println(name() + ": lights the stove and opens the smoke hatch");
    }
}

class WoodSauna extends Sauna {

    private final int logs;

    public WoodSauna(String name, int seats, int logs) {
        super(name, seats);
        this.logs = logs;
    }

    @Override
    public int heatUpMinutes() {
        return 75;
    }

    @Override
    public void prepare() {
        System.out.println(name() + ": carries " + logs + " logs in");
    }
}

class InfraredSauna extends Sauna {

    public InfraredSauna(String name, int seats) {
        super(name, seats);
    }

    @Override
    public int heatUpMinutes() {
        return 20;
    }

    @Override
    public void prepare() {
        System.out.println(name() + ": sets the panels to 60 C");
    }
}