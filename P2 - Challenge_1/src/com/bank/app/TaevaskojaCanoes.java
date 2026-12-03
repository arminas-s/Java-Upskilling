package com.bank.app;
import java.util.ArrayList;
import java.util.List;
//Canoes at Taevaskoja
interface RiverLog {

    void record(String entry);

    default void out(String canoe) {
        record(entry("OUT", canoe));
    }

    default void back(String canoe) {
        record(entry("BACK", canoe));
    }

    private String entry(String type, String canoe) {
        return "[" + type + "] " + canoe;
    }
}

interface Exportable {
    List<String> exportLog();
}

interface DeskLog extends RiverLog, Exportable {
}

class HireDesk implements DeskLog {

    private final List<String> lines = new ArrayList<>();

    @Override
    public void record(String entry) {
        lines.add(entry);
    }

    @Override
    public List<String> exportLog() {
        return List.copyOf(lines);
    }
}

public class TaevaskojaCanoes {

    public static void main(String[] args) {

        HireDesk desk = new HireDesk();
        
        desk.out("C-07");
        desk.out("C-12");
        desk.back("C-07");

        Exportable rescueService = desk;

        System.out.println("Log for the rescue service:");
        for (String line : rescueService.exportLog()) {
            System.out.println("  " + line);
        }

        try {
            rescueService.exportLog().add("[OUT] C-99");
        } catch (UnsupportedOperationException e) {
            System.out.println("BONUS: " + e);
        }
    }
}