package com.bank.app;
import java.util.*;
//The honey buyer in Setomaa
public class HoneyBuyer {

    public static class Honey {
        private final String kind;
        private final String beekeeper;
        private final double kg;

        public Honey(String kind, String beekeeper, double kg) {
            this.kind = kind;
            this.beekeeper = beekeeper;
            this.kg = kg;
        }

        public String getBeekeeper() {
            return beekeeper;
        }

        public double getKg() {
            return kg;
        }

        @Override
        public String toString() {
            return kind + "{" + beekeeper + ", " + String.format("%.2f", kg) + " kg}";
        }
    }

    public static class Linden extends Honey {
        public Linden(String beekeeper, double kg) {
            super("Linden", beekeeper, kg);
        }
    }

    public static class Buckwheat extends Honey {
        public Buckwheat(String beekeeper, double kg) {
            super("Buckwheat", beekeeper, kg);
        }
    }

    public static class Heather extends Honey {
        public Heather(String beekeeper, double kg) {
            super("Heather", beekeeper, kg);
        }
    }

    // error: incompatible types: List<Heather> cannot be converted to List<Honey>

    static double total(List<? extends Honey> list) {
        double sum = 0.0;

        for (Honey h : list) {
            sum += h.getKg();
        }

        return sum;
    }

    static <T extends Honey> T from(List<T> list, String beekeeper) {
        for (T h : list) {
            if (h.getBeekeeper().equals(beekeeper)) {
                return h;
            }
        }
        return null;
    }

    static void taste(List<? super Heather> list, String beekeeper) {
        list.add(new Heather(beekeeper, 0.25));
    }

    static void heaviestFirst(List<? extends Honey> list) {

        int heaviest = 0;

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).getKg() > list.get(heaviest).getKg()) {
                heaviest = i;
            }
        }
        // javac:
        // error: incompatible types: Honey cannot be converted to CAP#1

        swap(list, 0, heaviest);
    }

    private static <T> void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    static List<Honey> blend(
            List<? extends Honey> first,
            List<? extends Honey> second) {

        List<Honey> result = new ArrayList<>();
        result.addAll(first);
        result.addAll(second);

        return result;
    }

    public static void main(String[] args) {

        Locale.setDefault(Locale.ENGLISH);

        List<Linden> linden = new ArrayList<>();
        linden.add(new Linden("Maie", 6.50));
        linden.add(new Linden("Toomas", 3.25));

        List<Buckwheat> buckwheat = new ArrayList<>();
        buckwheat.add(new Buckwheat("Ilmar", 3.75));
        buckwheat.add(new Buckwheat("Aino", 8.00));

        List<Heather> heather = new ArrayList<>();
        heather.add(new Heather("Veera", 5.40));
        heather.add(new Heather("Ilmar", 4.60));

        System.out.println("Linden: " + linden);
        System.out.printf("Total: %.2f kg%n", total(linden));
        System.out.println("Buckwheat: " + buckwheat);
        System.out.printf("Total: %.2f kg%n", total(buckwheat));
        System.out.println("Heather: " + heather);
        System.out.printf("Total: %.2f kg%n", total(heather));

        Heather ilmarsHeather = from(heather, "Ilmar");
        Buckwheat ainosBuckwheat = from(buckwheat, "Aino");

        System.out.println("Ilmar's heather: " + ilmarsHeather);
        System.out.println("Aino's buckwheat: " + ainosBuckwheat);

        List<Heather> heatherBarrel = new ArrayList<>();
        taste(heatherBarrel, "Veera");
        System.out.println("Heather barrel: " + heatherBarrel);

        List<Honey> blendTank = new ArrayList<>();
        taste(blendTank, "Paul");
        System.out.println("Blend tank: " + blendTank);

        List<Object> van = new ArrayList<>();
        taste(van, "Toomas");
        System.out.println("Van: " + van);

        heaviestFirst(buckwheat);
        System.out.println("Buckwheat, heaviest first: " + buckwheat);

        List<Honey> blend = blend(linden, heather);

        // error: incompatible types:
        // List<CAP#1> cannot be converted to List<? super Heather>

        taste(blend, "Veera");

        System.out.printf("Blend: %d entries, %.2f kg%n", blend.size(), total(blend));
    }
}