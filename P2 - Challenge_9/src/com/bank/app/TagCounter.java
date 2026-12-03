package com.bank.app;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
//Counting tags with merge
public class TagCounter {
    public static void main(String[] args) {

        String[] tags = {"java", "jvm", "java", "records", "jvm", "java", "collections", "records", "java", "jvm"};

        Map<String, Integer> counts = new HashMap<>();

        for (String tag : tags) {
            counts.merge(tag, 1, Integer::sum);
        }

        TreeMap<String, Integer> sortedCounts = new TreeMap<>(counts);

        System.out.println("Tag counts (alphabetical)\n");
        System.out.printf("%-15s %s%n", "Tag", "Count");
        System.out.println("--------------- -----");

        int occurrences = 0;
        for (Map.Entry<String, Integer> entry : sortedCounts.entrySet()) {
            System.out.printf("%-15s %5d%n", entry.getKey(), entry.getValue());
            occurrences += entry.getValue();
        }

        System.out.println("--------------- -----");
        System.out.printf("%-15s %5d%n", "Distinct tags", sortedCounts.size());
        System.out.printf("%-15s %5d%n", "Occurrences", occurrences);
        System.out.printf("%-15s %5s%n", "Matches array", occurrences == tags.length ? "yes" : "no");

        LinkedHashSet<String> firstSeen = new LinkedHashSet<>();
        for (String tag : tags) {
            firstSeen.add(tag);
        }

        System.out.println("First seen: " + firstSeen);

        boolean removed = sortedCounts.entrySet().removeIf(entry -> entry.getValue() == 1);

        System.out.println("Seen more than once: " + sortedCounts + " (removeIf: " + removed + ")");

        String mostFrequentTag = null;
        int highestCount = 0;

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            String tag = entry.getKey();
            int count = entry.getValue();

            if (mostFrequentTag == null || count > highestCount || (count == highestCount &&
                    tag.compareTo(mostFrequentTag) < 0)) {

                mostFrequentTag = tag;
                highestCount = count;
            }
        }

        System.out.println();
        System.out.println("BONUS: most frequent tag is '" + mostFrequentTag + "' with " + highestCount +
                " occurrences");
    }
}