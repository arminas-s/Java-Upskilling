package com.bank.app;
import java.util.ArrayList;
import java.util.List;
//An atlas drawn in layers
import java.util.ArrayList;
import java.util.List;
public class SchoolAtlas {

    interface MapFeature {
        String name();
        String label();
    }

    record Island(String name, int areaKm2) implements MapFeature {
        @Override
        public String label() {
            return name + " (island, " + areaKm2 + " sq km)";
        }
    }

    record Lake(String name, double areaKm2) implements MapFeature {
        @Override
        public String label() {
            return name + " (lake, " + areaKm2 + " sq km)";
        }
    }

    record River(String name, int lengthKm) implements MapFeature {
        @Override
        public String label() {
            return name + " (river, " + lengthKm + " km)";
        }
    }

    interface Lookup<T> {
        T get(int index);
        int size();
    }

    static class Layer<T extends MapFeature> implements Lookup<T> {
        private final String name;
        private final List<T> features = new ArrayList<>();

        public Layer(String name) {
            this.name = name;
        }

        public void add(T feature) {
            features.add(feature);
        }

        @Override
        public T get(int index) {
            return features.get(index);
        }

        @Override
        public int size() {
            return features.size();
        }

        public String legend() {
            StringBuilder sb = new StringBuilder();
            sb.append(name).append(":\n");
            for (T feature : features) {
                sb.append("  ").append(feature.label()).append("\n");
            }
            return sb.toString();
        }
    }

    static <T extends MapFeature> T findByName(Lookup<T> lookup, String name) {
        for (int i = 0; i < lookup.size(); i++) {
            T feature = lookup.get(i);
            if (feature.name().equals(name)) {
                return feature;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        Layer<Island> islands = new Layer<>("Islands");
        islands.add(new Island("Saaremaa", 2673));
        islands.add(new Island("Hiiumaa", 989));
        islands.add(new Island("Muhu", 198));

        Layer<Lake> lakes = new Layer<>("Lakes");
        lakes.add(new Lake("Peipus", 3555.0));
        lakes.add(new Lake("Tamula", 2.09));

        Layer<River> rivers = new Layer<>("Rivers");
        rivers.add(new River("Pedja", 122));
        rivers.add(new River("Emajogi", 100));

        System.out.println("Layers: " + islands.size() + " islands, " + lakes.size() + " lakes, " +
                rivers.size() + " rivers");
        System.out.print(islands.legend());
        System.out.print(lakes.legend());

        Island muhu = findByName(islands, "Muhu");
        River pedja = findByName(rivers, "Pedja");
        Island vormsi = findByName(islands, "Vormsi");

        System.out.println("Muhu, found as an Island: " + muhu.areaKm2() + " sq km");
        System.out.println("Pedja, found as a River: " + pedja.lengthKm() + " km");
        System.out.println("Vormsi: " + vormsi);
    }
    //Error when adding a lake to the islands' layer: incompatible types: Lake cannot be converted to Island
    /*
    If Layer is declared as plain <T>:
    error: cannot find symbol
    symbol:   method label()
    location: variable feature of type T
    */
}