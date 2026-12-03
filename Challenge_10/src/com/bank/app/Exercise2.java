package com.bank.app;
import java.util.Arrays;
//An immutable team roster
public class Exercise2 {
    public record Team(String name, String[] members) {

        public Team {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Team name cannot be blank");
            }

            if (members == null) {
                throw new IllegalArgumentException("Members array cannot be null");
            }

            members = members.clone();
        }

        @Override
        public String[] members() {
            return members.clone();
        }

        public int size() {
            return members.length;
        }

        public Team withMember(String who) {
            String[] updated = Arrays.copyOf(members, members.length + 1);
            updated[members.length] = who;
            return new Team(name, updated);
        }

        @Override
        public String toString() {
            return String.format("%s (%d): %s", name, size(), Arrays.toString(members));
        }
    }

    public static void main(String[] args) {

        String[] initialMembers = { "Ada", "Grace" };

        Team original = new Team("Pioneers", initialMembers);

        Team increased = original.withMember("Alan").withMember("Linus");

        System.out.println();
        System.out.println("Before : " + original);
        System.out.println("After : " + increased);
        System.out.println("Original still: " + original);

        initialMembers[0] = "Whoever";
        System.out.println("Mutated the input array -> team still: " + original);

        String[] leaked = original.members();
        leaked[1] = "Changed";
        System.out.println("Mutated a returned array -> team still: " + original);
    }
}