package com.bank.app;
//Exercise 3 — Coffee order Builder
public class Coffee {
    private String size;
    private int shots;
    private boolean milk;
    private String syrup;
    private boolean decaf;

    public Coffee(String size, int shots, boolean milk, String syrup, boolean decaf) {

        if (size == null || size.trim().isEmpty()) {
            throw new IllegalArgumentException("Size cannot be blank");
        }

        if (shots < 1) {
            throw new IllegalArgumentException("Shots must be >= 1");
        }

        this.size = size;
        this.shots = shots;
        this.milk = milk;
        this.syrup = syrup;
        this.decaf = decaf;
    }

    public String getSize() {
        return size;
    }

    public int getShots() {
        return shots;
    }

    public boolean hasMilk() {
        return milk;
    }

    public String getSyrup() {
        return syrup;
    }

    public boolean isDecaf() {
        return decaf;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append(size).append(" coffee, ").append(shots).append(" shot(s)");

        if (milk) {
            result.append(", milk");
        }

        if (syrup != null && !syrup.isBlank()) {
            result.append(", ").append(syrup).append(" syrup");
        }

        if (decaf) {
            result.append(", decaf");
        }

        return result.toString();
    }
}
