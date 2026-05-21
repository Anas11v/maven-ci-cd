package com.bank;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BankServiceIT {
    private BankService service;

    @BeforeEach
    void setUp() {
        service = new BankService(new BankRepository());
        service.createAccount("CHK-1", 1_000.0);
        service.createAccount("SAV-1", 500.0);
    }

    @Test
    void transfersMoneyBetweenTwoAccounts() {
        service.transfer("CHK-1", "SAV-1", 250.0);

        assertEquals(750.0, service.getBalance("CHK-1"));
        assertEquals(750.0, service.getBalance("SAV-1"));
    }

    @Test
    void transferFailureDueToInsufficientBalanceDoesNotMoveMoney() {
        assertThrows(IllegalArgumentException.class, () -> service.transfer("SAV-1", "CHK-1", 750.0));

        assertEquals(1_000.0, service.getBalance("CHK-1"));
        assertEquals(500.0, service.getBalance("SAV-1"));
    }

    @Test
    void supportsMultipleSequentialOperations() {
        service.deposit("CHK-1", 100.0);
        service.withdraw("SAV-1", 75.0);
        service.transfer("CHK-1", "SAV-1", 225.0);

        assertEquals(875.0, service.getBalance("CHK-1"));
        assertEquals(650.0, service.getBalance("SAV-1"));
    }

    @Test
    void rejectsOperationsForMissingAccounts() {
        assertThrows(IllegalArgumentException.class, () -> service.deposit("MISSING", 50.0));
        assertThrows(IllegalArgumentException.class, () -> service.withdraw("MISSING", 50.0));
        assertThrows(IllegalArgumentException.class, () -> service.transfer("CHK-1", "MISSING", 50.0));
    }
}
