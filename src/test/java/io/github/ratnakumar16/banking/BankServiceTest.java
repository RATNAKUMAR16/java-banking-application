package io.github.ratnakumar16.banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankServiceTest {
    @Test
    void supportsDepositWithdrawTransferAndImmutableHistory() {
        BankService bank = new BankService();
        bank.openAccount("A1", "Priya", 10_000);
        bank.openAccount("A2", "Arjun", 5_000);
        bank.deposit("A1", 2_500, "Stipend");
        bank.transfer("A1", "A2", 4_000, "Split bill");
        bank.withdraw("A2", 1_000, "ATM");

        assertEquals(8_500, bank.balanceCents("A1"));
        assertEquals(8_000, bank.balanceCents("A2"));
        assertEquals(2, bank.history("A1").size());
        assertEquals(2, bank.history("A2").size());
        assertThrows(UnsupportedOperationException.class, () -> bank.history("A1").clear());
    }

    @Test
    void rejectsOverdraftAndSelfTransfer() {
        BankService bank = new BankService();
        bank.openAccount("A1", "Priya", 1_000);
        assertThrows(IllegalArgumentException.class, () -> bank.withdraw("A1", 1_001, "Too much"));
        assertThrows(IllegalArgumentException.class, () -> bank.transfer("A1", "A1", 100, "Self"));
    }
}
