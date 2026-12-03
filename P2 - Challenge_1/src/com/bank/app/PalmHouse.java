package com.bank.app;
//Climate in the Palm House
interface ClimateBand {
    double MIN_C = 16.0;
    double MAX_C = 30.0;

    default String status() {
        return "CLIMATE_OK";
    }

    static boolean isSafe(double celsius) {
        return celsius >= MIN_C && celsius <= MAX_C;
    }
}

interface Visitable {
    default boolean canVisit() {
        return false;
    }

    void open();

    default String status() {
        return "VISITABLE";
    }
}

public class PalmHouse implements ClimateBand, Visitable {

    private boolean open;
    private double target;

    /*
    Compiler throws an error if status() is not overridden:
    "class PalmHouse inherits unrelated defaults for status() from types ClimateBand and Visitable"
    */

    @Override
    public String status() {
        return ClimateBand.super.status() + " | " + Visitable.super.status();
    }

    @Override
    public void open() {
        open = true;
    }

    @Override
    public boolean canVisit() {
        return open;
    }

    public void setTarget(double celsius) {
        if (!ClimateBand.isSafe(celsius)) {
            throw new IllegalArgumentException("Temperature out of range: " + celsius);
        }
        target = celsius;
    }

    public double getTarget() {
        return target;
    }

    public static void main(String[] args) {
        PalmHouse palmHouse = new PalmHouse();

        boolean before = palmHouse.canVisit();
        palmHouse.open();
        boolean after = palmHouse.canVisit();

        System.out.println("Can visit: " + before + " before open(), " + after + " after"
        );

        try {
            palmHouse.setTarget(24.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Target: " + palmHouse.getTarget());
        System.out.println("Is 24.0 safe? " + ClimateBand.isSafe(24.0));
        System.out.println("Is 35.0 safe? " + ClimateBand.isSafe(35.0));
    }
}