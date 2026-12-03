package com.bank.app;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//The Pärnu beach clean-up
public class Exercise3 {
    public static void main(String[] args) {

        ArrayList<String> registered = new ArrayList<>();
        registered.add("Mari");
        registered.add("Jaan");
        registered.add("Kadri");

        CleanUp cleanUp = new CleanUp(registered);

        registered.add("Ott");

        System.out.println("Caller's own list: " + registered.size() + " names");
        System.out.println("Organiser's list: " + cleanUp.size() + " names");

        List<String> snapshot = cleanUp.snapshot();
        List<String> liveView = cleanUp.liveView();

        cleanUp.signUp("Kaur");

        System.out.println();
        System.out.println("Snapshot: " + snapshot);
        System.out.println("Live view: " + liveView);

        try {
            liveView.add("Anu");
        } catch (UnsupportedOperationException e) {
            System.out.println("Adding Anu through the live view: " + e.getClass().getSimpleName());
        }

        System.out.println();

        try {
            List.of("Liis", null);
        } catch (NullPointerException e) {
            System.out.println("BONUS: List.of with a null element: " + e.getClass().getSimpleName());
        }
    }

    static final class CleanUp {

        private final List<String> volunteers;

        CleanUp(List<String> preRegistered) {
            volunteers = new ArrayList<>(preRegistered);
        }

        void signUp(String name) {
            volunteers.add(name);
        }

        int size() {
            return volunteers.size();
        }

        List<String> snapshot() {
            return List.copyOf(volunteers);
        }

        List<String> liveView() {
            return Collections.unmodifiableList(volunteers);
        }
    }
}
