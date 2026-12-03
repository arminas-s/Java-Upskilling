package com.bank.app;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//The song festival running order
public class Exercise1 {
    public static void printProgramme(String label, List<String> songs) {
        System.out.println(label);

        for (int i = 0; i < songs.size(); i++) {
            System.out.println((i + 1) + ". " + songs.get(i));
        }
    }

    public static void main(String[] args) {

        List<String> programme = new ArrayList<>();

        System.out.println("Programme empty? " + programme.isEmpty());

        programme.add("Mu isamaa on minu arm");
        programme.add("Koit");
        programme.add("Ta lendab mesipuu poole");
        programme.add("Kungla rahvas");

        System.out.println("The list prints itself:");
        System.out.println(programme);

        programme.add(1, "Kaunimad laulud");
        printProgramme("After the insert:", programme);

        String replaced = programme.set(4, "Kaera-Jaan");
        System.out.println("set(4) replaced " + replaced + " with Kaera-Jaan");

        List<String> encores = new ArrayList<>();
        encores.add("Ilus maa");
        encores.add("Isamaa ilu hoieldes");

        System.out.println("Encores: " + encores);

        programme.addAll(encores);

        printProgramme("Final running order:", programme);

        System.out.println(
                "Opening: " + programme.get(0)
                + " | Closing: " + programme.get(programme.size() - 1)
                + " | Songs: " + programme.size());

        String[] encoreArray = encores.toArray(new String[0]);
        System.out.println("BONUS: encores as an array " + Arrays.toString(encoreArray));
    }
}
