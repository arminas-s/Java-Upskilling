package com.bank.app;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//Service anniversary board
public class Exercise3 {
    private static final LocalDate REVIEW_DAY = LocalDate.of(2026, 8, 24);

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Liis", LocalDate.of(2019, 3, 11)),
                new Employee("Toomas", LocalDate.of(2021, 8, 24)),
                new Employee("Anu", LocalDate.of(2016, 2, 29)),
                new Employee("Priit", LocalDate.of(2024, 11, 5))
        );

        System.out.println("Review day: " + REVIEW_DAY);

        ArrayList<LocalDate> anniversaries = new ArrayList<>();

        for (Employee employee : employees) {
            System.out.println();

            printRow(employee, REVIEW_DAY);

            anniversaries.add(nextAnniversary(employee.joined(), REVIEW_DAY));
        }

        Collections.sort(anniversaries);

        System.out.println();
        System.out.println("Anniversaries in order: " + anniversaries);
        System.out.println("Next one to celebrate: " + Collections.min(anniversaries));
        System.out.println();
        System.out.println("BONUS: " + Period.between(REVIEW_DAY, employees.get(0).joined()));
        System.out.println("BONUS: a negative period means the second date comes before the first");
    }

    static void printRow(Employee person, LocalDate on) {

        LocalDate joined = person.joined();

        System.out.println(person.name() + " (joined " + joined + ")");

        Period period = Period.between(joined, on);

        long totalMonths = ChronoUnit.MONTHS.between(joined, on);
        long totalDays = ChronoUnit.DAYS.between(joined, on);
        int years = period.getYears();

        System.out.printf("  %-12s : %d y %d m %d d%n", "Period", period.getYears(), period.getMonths(),
                period.getDays());
        System.out.printf("  %-12s : %d%n", "Total months", totalMonths);
        System.out.printf("  %-12s : %d%n", "Total days", totalDays);

        String howLong = "completed years = " + years + " (not the " + totalMonths + " or the " + totalDays + ")";

        if (years != 0 && years % 5 == 0) {
            howLong += " - MILESTONE";
        }

        System.out.printf("  %-12s : %s%n", "How long", howLong);

        LocalDate next = nextAnniversary(joined, on);

        long daysUntil = ChronoUnit.DAYS.between(on, next);

        String nextLine = next + " in " + daysUntil + " days";

        if (next.getDayOfMonth() != joined.getDayOfMonth()) {
            nextLine += " - clamped, " + joined.getDayOfMonth() + " " + joined.getMonth() + " does not exist in " +
                    next.getYear();
        }

        System.out.printf("  %-12s : %s%n", "Next", nextLine);
    }

    static LocalDate nextAnniversary(LocalDate joined, LocalDate on) {

        int completedYears = Period.between(joined, on).getYears();

        return joined.plusYears(completedYears + 1);
    }
}

record Employee(String name, LocalDate joined) {
}