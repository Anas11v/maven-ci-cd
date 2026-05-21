package com.bank;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BankAccountTest {
    @Test
    void depositAddsPositiveAmountToBalance() {
        BankAccount account = new BankAccount("A-100", 100.0);

        account.deposit(50.0);

        assertEquals(150.0, account.getBalance());
    }

    @Test
    void depositRejectsInvalidAmounts() {
        BankAccount account = new BankAccount("A-100", 100.0);

        assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10.0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(Double.NaN));
    }

    @Test
    void withdrawSubtractsPositiveAmountFromBalance() {
        BankAccount account = new BankAccount("A-100", 100.0);

        account.withdraw(40.0);

        assertEquals(60.0, account.getBalance());
    }

    @Test
    void withdrawRejectsInvalidAmounts() {
        BankAccount account = new BankAccount("A-100", 100.0);

        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0.0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-10.0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(Double.POSITIVE_INFINITY));
    }

    @Test
    void withdrawRejectsInsufficientFundsAndKeepsBalanceUnchanged() {
        BankAccount account = new BankAccount("A-100", 100.0);

        assertThrows(IllegalArgumentException.class, () -> account.withdraw(125.0));

        assertEquals(100.0, account.getBalance());
    }

    @Test
    void constructorRejectsInvalidAccountData() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("", 100.0));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("A-100", -1.0));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("A-100", Double.NaN));
    }
}
