package com.bank.app;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Deque;
//Boarding the Virtsu ferry
public class Exercise1 {
    private static final int DECK_SPACES = 4;

    record Vehicle(String plate, String driver) {
        @Override
        public String toString() {
            return plate + " (" + driver + ")";
        }
    }

    public static Queue<Vehicle> arrivalLane() {
        Queue<Vehicle> lane = new ArrayDeque<>();

        lane.offer(new Vehicle("123ABC", "Anna"));
        lane.offer(new Vehicle("456BCD", "Ott"));
        lane.offer(new Vehicle("789CDE", "Kaur"));
        lane.offer(new Vehicle("234DEF", "Tiina"));
        lane.offer(new Vehicle("567EFG", "Andres"));
        lane.offer(new Vehicle("890FGH", "Epp"));

        return lane;
    }

    public static void main(String[] args) {

        Queue<Vehicle> lane = arrivalLane();

        System.out.println("Waiting in the lane: " + lane.size());
        System.out.println("Next to board: " + lane.peek());

        for (int i = 1; i <= DECK_SPACES; i++) {
            System.out.println("Boarding " + i + ": " + lane.poll());
        }

        System.out.println("Ferry sailed with " + DECK_SPACES + " vehicles.");
        System.out.println("Still waiting: " + lane.size());

        Vehicle waiting;
        while ((waiting = lane.poll()) != null) {
            System.out.println("Waits for the next ferry: " + waiting);
        }

        System.out.println("Lane empty: " + lane.isEmpty());

        Deque<Vehicle> deque = new ArrayDeque<>(arrivalLane());

        deque.addFirst(new Vehicle("999AMB", "Anu"));
        System.out.println("BONUS: " + deque.peekFirst() + " jumps to the head.");

        Vehicle first = deque.poll();
        Vehicle second = deque.poll();
        Vehicle third = deque.poll();

        System.out.println("BONUS: boarding order now " + first + ", " + second + ", " + third);
    }
}