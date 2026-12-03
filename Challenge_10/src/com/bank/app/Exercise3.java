package com.bank.app;
import java.math.BigDecimal;
//An immutable shopping cart
public class Exercise3 {
    public record Money(BigDecimal amount, String currency) {

        public Money {
            if (amount == null) {
                throw new IllegalArgumentException("amount must not be null");
            }

            if (currency == null || !currency.matches("[A-Za-z]{3}")) {
                throw new IllegalArgumentException("currency must be exactly 3 letters, got " + currency);
            }

            currency = currency.toUpperCase();
        }

        public static Money of(String amount, String currency) {
            return new Money(new BigDecimal(amount), currency);
        }

        public Money plus(Money other) {
            if (!currency.equals(other.currency)) {
                throw new IllegalArgumentException(
                        "currency mismatch: " + currency + " vs " + other.currency);
            }

            return new Money(amount.add(other.amount), currency);
        }

        public Money times(int n) {
            return new Money(amount.multiply(BigDecimal.valueOf(n)), currency);
        }

        @Override
        public String toString() {
            return amount.setScale(2) + " " + currency;
        }
    }

    public record Item(String name, Money price) {

        public static Money total(Item[] items) {
            if (items == null || items.length == 0) {
                return Money.of("0.00", "EUR");
            }

            Money total = Money.of("0.00", items[0].price().currency());

            for (Item item : items) {
                total = total.plus(item.price());
            }

            return total;
        }
    }

    public static void main(String[] args) {

        Item[] items = {
                new Item("coffee", Money.of("2.50", "EUR")),
                new Item("cake", Money.of("3.20", "EUR")),
                new Item("tea", Money.of("1.80", "EUR"))
        };

        System.out.println();

        for (Item item : items) {
            System.out.println(item.name() + ": " + item.price());
        }

        System.out.println("grand total: " + Item.total(items));

        System.out.println("3x coffee: " + items[0].price().times(3));

        try {
            Money invalid = Money.of("10.00", "EU");
            System.out.println(invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("caught: " + e.getMessage());
        }
    }
}
