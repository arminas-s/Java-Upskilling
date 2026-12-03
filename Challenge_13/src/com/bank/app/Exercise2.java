package com.bank.app;
import java.util.ArrayList;
import java.util.List;
//The ski marathon start list
public class Exercise2 {
    record Skier(String name, String city, int bib) {
        @Override
        public String toString() {
            return bib + " " + name;
        }
    }

    public static void main(String[] args) {

        List<Skier> startList = new ArrayList<>();

        startList.add(new Skier("Mari", "Tartu", 121));
        startList.add(new Skier("Jaan", "Tallinn", 208));
        startList.add(new Skier("Kadri", "Pärnu", 314));
        startList.add(new Skier("Toomas", "Narva", 407));
        startList.add(new Skier("Mari", "Tartu", 121));
        startList.add(new Skier("Liis", "Tartu", 512));

        System.out.println("Start list: " + startList);
        System.out.println("Entries: " + startList.size());

        Skier mariTartu = new Skier("Mari", "Tartu", 121);
        Skier mariNarva = new Skier("Mari", "Narva", 121);
        Skier priitTallinn = new Skier("Priit", "Tallinn", 900);
        Skier liisTartu = new Skier("Liis", "Tartu", 512);

        System.out.println("contains Mari of Tartu: " + startList.contains(mariTartu));
        System.out.println("contains Mari of Narva: " + startList.contains(mariNarva));
        System.out.println("indexOf Priit: " + startList.indexOf(priitTallinn));
        System.out.println("Liis is at index " + startList.indexOf(liisTartu));

        int first = startList.indexOf(mariTartu);
        int last = startList.lastIndexOf(mariTartu);

        System.out.println("indexOf Mari of Tartu: " + first);
        System.out.println("lastIndexOf Mari of Tartu: " + last);

        boolean duplicate = first != last;

        if (duplicate) {
            startList.remove(last);
        }

        System.out.println("Duplicate removed: " + duplicate);

        System.out.println("Start list: " + startList);
        System.out.println("Entries: " + startList.size());
        System.out.println("Liis is at index " + startList.indexOf(liisTartu));
        System.out.println("Mari of Tartu still entered: " + startList.contains(mariTartu));

        List<Integer> bibs = new ArrayList<>();

        for (Skier skier : startList) {
            bibs.add(skier.bib());
        }

        System.out.println("Bibs: " + bibs);

        Integer gone = bibs.remove(2);
        System.out.println("remove(2) returned: " + gone);
        System.out.println("Bibs: " + bibs);

        boolean removed = bibs.remove(Integer.valueOf(121));
        System.out.println("remove(Integer.valueOf(121)) returned: " + removed);
        System.out.println("Bibs: " + bibs);

        List<Integer> spare = new ArrayList<>(24);
        System.out.println("BONUS: new ArrayList<>(24) starts with size " + spare.size());
    }
}
