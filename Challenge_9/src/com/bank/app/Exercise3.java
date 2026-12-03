package com.bank.app;
//Exercise 3 — Coffee order Builder
public class Exercise3 {
    public static void main(String[] args) {

        Coffee order1 = new CoffeeBuilder().build();
        Coffee order2 = new CoffeeBuilder().size("L").shots(2).milk().syrup("vanilla").build();
        Coffee order3 = new CoffeeBuilder().size("S").decaf().build();

        System.out.println("Order 1: " + order1);
        System.out.println("Order 2: " + order2);
        System.out.println("Order 3: " + order3);
    }
}

