package com.bank;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class BankRepository {
    private final Map<String, BankAccount> accounts = new ConcurrentHashMap<>();

    public void save(BankAccount account) {
        Objects.requireNonNull(account, "account must not be null");
        accounts.put(account.getId(), account);
    }

    public BankAccount findById(String id) {
        return accounts.get(id);
    }
}
