package com.bank.app;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
//Hanging the Tartu exhibition
public class Exercise4 {
    static record Piece(String artist, double widthCm) {
        @Override
        public String toString() {
            return artist;
        }
    }

    public static void main(String[] args) {

        List<Piece> wall = new ArrayList<>();
        wall.add(new Piece("Mari", 42.5));
        wall.add(new Piece("Liis", 38.0));
        wall.add(new Piece("Jaan", 125.0));
        wall.add(new Piece("Toomas", 160.0));
        wall.add(new Piece("Kadri", 51.0));
        wall.add(new Piece("Priit", 94.0));

        System.out.println("Hanging order: " + wall);

        String result = takeDownBroken(new ArrayList<>(wall));
        System.out.println("Broken pass threw: " + result);

        List<Piece> sideRoom = takeDownWide(wall);

        System.out.println("Main wall: " + wall);
        System.out.println("Side room: " + sideRoom);

        System.out.printf("Main wall uses: %.1f cm%n", wallUsed(wall));

        try {
            Iterator<Piece> itr = sideRoom.iterator();
            itr.remove();
        } catch (IllegalStateException e) {
            System.out.println("BONUS: bare remove() threw " + e.getClass().getSimpleName());
        }
    }

    static String takeDownBroken(List<Piece> wall) {
        try {
            for (Piece p : wall) {
                if (p.widthCm() > 80.0) {
                    wall.remove(p);
                }
            }
            return "no exception";
        } catch (ConcurrentModificationException e) {
            return e.getClass().getSimpleName();
        }
    }

    static List<Piece> takeDownWide(List<Piece> wall) {

        List<Piece> sideRoom = new ArrayList<>();
        Iterator<Piece> itr = wall.iterator();

        while (itr.hasNext()) {
            Piece p = itr.next();

            if (p.widthCm() > 80.0) {
                sideRoom.add(p);
                itr.remove();
            }
        }

        return sideRoom;
    }

    static double wallUsed(List<Piece> wall) {
        double total = 0.0;

        for (Piece p : wall) {
            total += p.widthCm();
        }

        return total;
    }
}
