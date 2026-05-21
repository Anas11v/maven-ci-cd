package com.bank;

import java.util.Objects;

public final class BankService {
    private final BankRepository repository;

    public BankService(BankRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
    }

    public void createAccount(String id, double balance) {
        BankAccount account = new BankAccount(id, balance);
        repository.save(account);
    }

    public void deposit(String id, double amount) {
        getRequiredAccount(id).deposit(amount);
    }

    public void withdraw(String id, double amount) {
        getRequiredAccount(id).withdraw(amount);
    }

    public void transfer(String fromId, String toId, double amount) {
        BankAccount from = getRequiredAccount(fromId);
        BankAccount to = getRequiredAccount(toId);

        from.withdraw(amount);
        to.deposit(amount);
    }

    public double getBalance(String id) {
        return getRequiredAccount(id).getBalance();
    }

    private BankAccount getRequiredAccount(String id) {
        BankAccount account = repository.findById(id);
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + id);
        }
        return account;
    }
}
