package com.bank.app;
import java.util.*;
//Sorting the household rubbish
public class Exercise4 {
    enum Material {
        PAPER, PLASTIC, METAL, GLASS, FOOD, TEXTILE
    }

    record Item(String name, Material material) {
    }

    enum Bin {

        PAPER_BIN("blue") {
            @Override
            public boolean accepts(Material material) {
                return material == Material.PAPER;
            }
        },

        PACKAGING("yellow") {
            @Override
            public boolean accepts(Material material) {
                return material == Material.PLASTIC || material == Material.METAL;
            }
        },

        GLASS_BIN("green") {
            @Override
            public boolean accepts(Material material) {
                return material == Material.GLASS;
            }
        },

        BIO("brown") {
            @Override
            public boolean accepts(Material material) {
                return material == Material.FOOD;
            }
        },

        MIXED("grey") {
            @Override
            public boolean accepts(Material material) {
                return true;
            }
        };

        private final String colour;

        Bin(String colour) {
            this.colour = colour;
        }

        public String colour() {
            return colour;
        }

        public abstract boolean accepts(Material material);
    }

    static Bin binFor(Item item, EnumSet<Bin> available) {
        for (Bin bin : available) {
            if (bin.accepts(item.material())) {
                return bin;
            }
        }
        return Bin.MIXED;
    }

    public static void main(String[] args) {

        List<Item> bag = List.of(
                new Item("newspaper", Material.PAPER),
                new Item("yoghurt pot", Material.PLASTIC),
                new Item("jam jar", Material.GLASS),
                new Item("apple core", Material.FOOD),
                new Item("tin can", Material.METAL),
                new Item("old T-shirt", Material.TEXTILE),
                new Item("cardboard box", Material.PAPER),
                new Item("coffee grounds", Material.FOOD),
                new Item("wine bottle", Material.GLASS)
        );

        EnumSet<Bin> available = EnumSet.of(Bin.PAPER_BIN, Bin.PACKAGING, Bin.BIO, Bin.MIXED);

        System.out.println("Bins in the yard: " + available);
        System.out.println("Missing bins : " + EnumSet.complementOf(available));
        System.out.println();

        EnumMap<Bin, Integer> tally = new EnumMap<>(Bin.class);

        for (Bin bin : available) {
            tally.put(bin, 0);
        }

        for (Item item : bag) {
            Bin bin = binFor(item, available);

            System.out.printf("%-15s -> %s (%s)%n", item.name(), bin, bin.colour());

            tally.put(bin, tally.get(bin) + 1);
        }

        System.out.println();
        System.out.println("Tally: " + tally);

        for (Bin bin : available) {
            System.out.printf("%-10s %-6s %d item(s)%n", bin, bin.colour(), tally.get(bin));
        }

        EnumSet<Bin> allBins = EnumSet.allOf(Bin.class);

        EnumMap<Bin, Integer> bonus = new EnumMap<>(Bin.class);

        for (Bin bin : allBins) {
            bonus.put(bin, 0);
        }

        for (Item item : bag) {
            Bin bin = binFor(item, allBins);
            bonus.put(bin, bonus.get(bin) + 1);
        }

        System.out.println();
        System.out.println("BONUS: with a glass bin: " + bonus);
    }
}