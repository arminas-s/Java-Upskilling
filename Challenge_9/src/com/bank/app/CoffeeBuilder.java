package com.bank.app;
//Exercise 3 — Coffee order Builder
public class CoffeeBuilder {
    private String size = "M";
    private int shots = 1;
    private boolean milk = false;
    private String syrup = null;
    private boolean decaf = false;

    public CoffeeBuilder size(String size) {
        this.size = size;
        return this;
    }

    public CoffeeBuilder shots(int shots) {
        this.shots = shots;
        return this;
    }

    public CoffeeBuilder milk() {
        this.milk = true;
        return this;
    }

    public CoffeeBuilder syrup(String name) {
        this.syrup = name;
        return this;
    }

    public CoffeeBuilder decaf() {
        this.decaf = true;
        return this;
    }

    public Coffee build() {
        return new Coffee(size, shots, milk, syrup, decaf);
    }
}
