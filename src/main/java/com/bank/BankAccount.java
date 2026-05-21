package com.bank;

import java.util.Objects;

public final class BankAccount {
    private final String id;
    private double balance;

    public BankAccount(String id, double balance) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Account id must not be blank");
        }
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Initial balance must be zero or greater");
        }
        this.id = id;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public synchronized double getBalance() {
        return balance;
    }

    public synchronized void deposit(double amount) {
        validatePositiveAmount(amount, "deposit");
        balance += amount;
    }

    public synchronized void withdraw(double amount) {
        validatePositiveAmount(amount, "withdraw");
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
    }

    private static void validatePositiveAmount(double amount, String operation) {
        Objects.requireNonNull(operation, "operation must not be null");
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid " + operation + " amount");
        }
    }
}
