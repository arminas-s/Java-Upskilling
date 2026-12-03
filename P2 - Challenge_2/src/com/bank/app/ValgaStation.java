package com.bank.app;
//Changing trains at Valga

/*
call next() 3 times:
status: boarding
status: departed
already departed
status: departed
*/

interface Display {
    void show(String line);
}

class LegacyBoard {
    void putRow(int row, String text) {
        System.out.println("[board row " + row + "] " + text);
    }
}

class BoardAdapter implements Display {
    private final LegacyBoard board;

    public BoardAdapter(LegacyBoard board) {
        this.board = board;
    }

    @Override
    public void show(String line) {
        board.putRow(1, line.toUpperCase());
    }
}

class Loudspeaker {
    void say(String text) {
        System.out.println("[speaker] " + text);
    }
}

class PlatformLamp {
    void green(int platform) {
        System.out.println("[lamp " + platform + "] green");
    }

    void off(int platform) {
        System.out.println("[lamp " + platform + "] off");
    }
}

class PlatformAnnouncer {
    private final String train;
    private final int platform;

    private final Display board = new BoardAdapter(new LegacyBoard());
    private final Loudspeaker speaker = new Loudspeaker();
    private final PlatformLamp lamp = new PlatformLamp();

    public PlatformAnnouncer(String train, int platform) {
        this.train = train;
        this.platform = platform;
    }

    public void boarding() {
        board.show(train + " boarding, platform " + platform);
        speaker.say("The " + train + " boards at platform " + platform + ".");
        lamp.green(platform);
    }

    public void departed() {
        board.show(train + " departed");
        lamp.off(platform);
    }
}

interface TrainState {
    TrainState next(PlatformAnnouncer announcer);
    String name();
}

class Waiting implements TrainState {
    @Override
    public TrainState next(PlatformAnnouncer announcer) {
        announcer.boarding();
        return new Boarding();
    }

    @Override
    public String name() {
        return "waiting";
    }
}

class Boarding implements TrainState {
    @Override
    public TrainState next(PlatformAnnouncer announcer) {
        announcer.departed();
        return new Departed();
    }

    @Override
    public String name() {
        return "boarding";
    }
}

class Departed implements TrainState {
    @Override
    public TrainState next(PlatformAnnouncer announcer) {
        System.out.println("already departed");
        return this;
    }

    @Override
    public String name() {
        return "departed";
    }
}

class Connection {
    private TrainState state;
    private final PlatformAnnouncer announcer;

    public Connection(PlatformAnnouncer announcer, TrainState startingState) {
        this.announcer = announcer;
        this.state = startingState;
    }

    public void next() {
        state = state.next(announcer);
        System.out.println("status: " + state.name());
    }

    public String status() {
        return state.name();
    }
}

public class ValgaStation {
    public static void main(String[] args) {

        PlatformAnnouncer announcer = new PlatformAnnouncer("17:52 to Tartu", 2);
        Connection connection = new Connection(announcer, new Waiting());

        System.out.println("status: " + connection.status());

        connection.next();
        connection.next();
        connection.next();
    }
}