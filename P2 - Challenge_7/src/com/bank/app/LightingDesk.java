package com.bank.app;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Function;
import java.util.function.Supplier;
//The Estonia Theatre lighting desk
public class LightingDesk {

    static class Desk {
        private int level;

        public Desk(int level) {
            this.level = level;
        }

        public int getLevel() {
            return level;
        }

        public void setLevel(int level) {
            this.level = level;
        }

        public String status() {
            return "stage wash at " + level + "%";
        }
    }

    static class CueCounter implements Supplier<String> {
        private int next = 1;

        @Override
        public String get() {
            return String.format("Q-%03d", next++);
        }
    }

    public static void read(String reader, Desk desk, Function<Integer, String> formatter) {
        System.out.println(reader + ": " + formatter.apply(desk.getLevel()));
    }

    public static void main(String[] args) {

        Desk desk = new Desk(40);
        CueCounter cues = new CueCounter();
        Deque<Runnable> undo = new ArrayDeque<>();

        Supplier<String> monitor = desk::status;

        desk.setLevel(desk.getLevel() + 30);
        undo.push(() -> desk.setLevel(desk.getLevel() - 30));
        System.out.println(cues.get() + " raise 30 -> " + desk.status());

        desk.setLevel(desk.getLevel() - 15);
        undo.push(() -> desk.setLevel(desk.getLevel() + 15));
        System.out.println(cues.get() + " lower 15 -> " + desk.status());

        int beforeBlackout = desk.getLevel();
        desk.setLevel(0);
        undo.push(() -> desk.setLevel(beforeBlackout));
        System.out.println(cues.get() + " blackout -> " + desk.status());

        undo.pop().run();
        System.out.println("undo blackout -> " + desk.status());

        undo.pop().run();
        System.out.println("monitor: " + monitor.get());

        // Monitor is a reference method to desk::status and is connected to the object and not to the level value.
        // Object was later modified and monitors outcome is level 70% and not the original 40%.

        Function<Integer, Integer> toDmx =percent -> percent * 255 / 100;
        Function<Integer, String> technicianReader = toDmx.andThen(dmx -> "DMX " + dmx);
        Function<Integer, String> dimmerRackReader = toDmx.andThen(dmx -> Integer.toHexString(dmx).toUpperCase());

        read("stage manager", desk, p -> p + "%");
        read("technician", desk, technicianReader);
        read("dimmer rack", desk, dimmerRackReader);

        System.out.println("BONUS: next cue would be " + cues.get());
    }
}