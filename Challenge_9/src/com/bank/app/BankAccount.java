package com.bank.app;
//Exercise 1 — Bank account with validation
public class BankAccount {
    private String owner;
    private int balanceCents;

    public BankAccount(String owner, int openingBalanceCents) {
        if (owner == null || owner.trim().isEmpty()) {
            throw new IllegalArgumentException("owner cannot be blank");
        }

        if (openingBalanceCents < 0) {
            throw new IllegalArgumentException("opening balance cannot be negative");
        }

        this.owner = owner;
        this.balanceCents = openingBalanceCents;
    }

    public void deposit(int cents) {
        if (cents <= 0) {
            throw new IllegalArgumentException("deposit amount must be positive");
        }

        balanceCents += cents;
    }

    public void withdraw(int cents) {
        if (cents <= 0) {
            throw new IllegalArgumentException("withdrawal amount must be positive");
        }

        if (cents > balanceCents) {
            throw new IllegalArgumentException("insufficient funds");
        }

        balanceCents -= cents;
    }

    public void transfer(BankAccount other, int cents) {
        if (other == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }

        withdraw(cents);
        other.deposit(cents);
    }

    public String getOwner() {
        return owner;
    }

    public int getBalanceCents() {
        return balanceCents;
    }

    @Override
    public String toString() {
        return String.format("%s: %.2f EUR", owner, balanceCents / 100.00);
    }

    public static void main(String[] args) {
        BankAccount annaBA = new BankAccount("Anna", 5000);

        System.out.println("\nOpened  -> " + annaBA);
        annaBA.deposit(2550);
        System.out.println("Deposit -> " + annaBA);
        annaBA.withdraw(1000);
        System.out.println("Withdraw-> " + annaBA);

        try {
            annaBA.withdraw(7000);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("Balance stays -> " + annaBA);

        BankAccount mariBA = new BankAccount("Mari", 0);

        annaBA.transfer(mariBA, 2000);

        System.out.println("BONUS: " + annaBA);
        System.out.println("BONUS: " + mariBA);
    }
}

