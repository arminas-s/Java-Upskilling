package com.bank.app;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//A night at the observatory
record Frame(int exposure, String filter) implements Comparable<Frame> {

    @Override
    public int compareTo(Frame other) {
        int result = Integer.compare(this.exposure, other.exposure);

        if (result == 0) {
            result = this.filter.compareTo(other.filter);
        }

        return result;
    }

    @Override
    public String toString() {
        return exposure + " s " + filter;
    }
}

class Dome implements AutoCloseable {

    public Dome() {
        System.out.println("dome opens");
    }

    @Override
    public void close() {
        System.out.println("dome closes");
    }
}

class Camera implements AutoCloseable {

    private final boolean failOnClose;

    public Camera(boolean failOnClose) {
        this.failOnClose = failOnClose;
        System.out.println("camera opens");
    }

    @Override
    public void close() throws Exception {
        if (failOnClose) {
            throw new Exception("shutter stuck");
        }
        System.out.println("camera closes");
    }
}

public class ObservatoryNight {

    public static void main(String[] args) {

        List<Frame> frames = new ArrayList<>();

        frames.add(new Frame(30, "R"));
        frames.add(new Frame(60, "G"));
        frames.add(new Frame(30, "B"));
        frames.add(new Frame(120, "R"));
        frames.add(new Frame(60, "B"));

        System.out.println("Taken: " + frames);

        Collections.sort(frames);

        System.out.println("Sorted: " + frames);

        Frame b30 = new Frame(30, "B");
        Frame r30 = new Frame(30, "R");
        Frame r30a = new Frame(30, "R");

        System.out.println("30 s B vs 30 s R: compareTo " + Integer.signum(b30.compareTo(r30)) + ", equals " +
                b30.equals(r30));
        System.out.println("30 s R vs 30 s R: compareTo " + Integer.signum(r30.compareTo(r30a)) + ", equals " +
                r30.equals(r30a));
        System.out.println("Clear night:");

        try (Dome dome = new Dome();
             Camera camera = new Camera(false)) {
            System.out.println("frame 30 s R");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Cloudy night:");

        try (Dome dome = new Dome();
             Camera camera = new Camera(true)) {

            throw new Exception("clouds over the dome");

        } catch (Exception e) {

            System.out.println("primary: " + e.getMessage());

            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("suppressed: " + suppressed.getMessage());
            }
        }

        System.out.println("BONUS: shortest " + Collections.min(frames) + ", longest " + Collections.max(frames));
    }
}