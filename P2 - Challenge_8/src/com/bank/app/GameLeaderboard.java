package com.bank.app;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
//A ranked leaderboard
public class GameLeaderboard {

    public record Score(String player, int points) {
    }

    public static class Leaderboard implements Iterable<Score> {
        private final ArrayList<Score> scores = new ArrayList<>();

        private final Comparator<Score> ranking = Comparator.comparingInt(Score::points).reversed()
                .thenComparing(Score::player);

        public boolean add(Score score) {
            int index = Collections.binarySearch(scores, score, ranking);

            if (index >= 0) {
                return false;
            }

            int insertionPoint = -index - 1;
            scores.add(insertionPoint, score);
            return true;
        }

        @Override
        public Iterator<Score> iterator() {
            return scores.iterator();
        }
    }

    public static void main(String[] args) {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.add(new Score("Jaan", 735));
        leaderboard.add(new Score("Anu", 610));
        leaderboard.add(new Score("Kristo", 610));
        leaderboard.add(new Score("Mari", 420));
        leaderboard.add(new Score("Peeter", 285));

        boolean addedAgain = leaderboard.add(new Score("Anu", 610));
        System.out.println("Anu - 610 added again: " + addedAgain);

        int rank = 1;
        for (Score score : leaderboard) {
            System.out.println(rank + ". " + score.player() + " - " + score.points());
            rank++;
        }

        Iterator<Score> iterator = leaderboard.iterator();
        if (iterator.hasNext()) {
            System.out.println("Leader: " + iterator.next().player());
        }

        StringBuilder top3 = new StringBuilder();
        int count = 0;

        for (Score score : leaderboard) {
            if (count == 3) {
                break;
            }

            if (count > 0) {
                top3.append(", ");
            }

            top3.append(score.player());
            count++;
        }
        System.out.println("BONUS: top 3 = " + top3);
    }
}