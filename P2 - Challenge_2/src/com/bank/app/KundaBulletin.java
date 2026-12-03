package com.bank.app;
import java.util.ArrayList;
import java.util.List;
//The bulletin of Kunda harbour
interface Formatter {
    String format(String data);
}

class CsvFormatter implements Formatter {
    @Override
    public String format(String data) {
        return "[CSV] " + data;
    }
}

class PdfFormatter implements Formatter {
    @Override
    public String format(String data) {
        return "[PDF] " + data;
    }
}

class XmlFormatter implements Formatter {
    @Override
    public String format(String data) {
        return "<xml>" + data + "</xml>";
    }
}

interface ReportLogger {
    void log(String entry);
}

class ConsoleLogger implements ReportLogger {
    @Override
    public void log(String entry) {
        System.out.println("[screen] " + entry);
    }
}

class ListLogger implements ReportLogger {
    private final List<String> logs = new ArrayList<>();

    @Override
    public void log(String entry) {
        logs.add(entry);
    }

    public List<String> getLogs() {
        return new ArrayList<>(logs);
    }
}

class ReportService {
    private final ReportLogger logger;

    public ReportService(ReportLogger logger) {
        this.logger = logger;
    }

    public void generate(Formatter formatter, String data) {
        String result = formatter.format(data);
        logger.log(result);
    }
}

public class KundaBulletin {

    public static void main(String[] args) {
        /*
        breaks OCP:
        String result = "[CSV] " + data;
        braks DIP:
        System.out.println(result);
        */
        System.out.println("-- PdfFormatter + ConsoleLogger --");

        ReportService consoleService = new ReportService(new ConsoleLogger());

        consoleService.generate(new PdfFormatter(),"Grain: 2 ships waiting");

        System.out.println("-- CsvFormatter + ListLogger --");

        ListLogger listLogger = new ListLogger();
        ReportService listService = new ReportService(listLogger);

        listService.generate(new CsvFormatter(),"Pulpwood: 3 ships loading");

        listService.generate(new CsvFormatter(),"Peat: 1 ship in");

        System.out.println("Captured log entries: " + listLogger.getLogs());

        List<String> expected = List.of("[CSV] Pulpwood: 3 ships loading", "[CSV] Peat: 1 ship in");

        System.out.println("DIP verified: " + listLogger.getLogs().equals(expected));

        System.out.println("-- XmlFormatter + ConsoleLogger --");

        consoleService.generate(new XmlFormatter(),"Woodchips: 1 ship loading");
    }
}