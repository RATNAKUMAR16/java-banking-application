package io.github.ratnakumar16.banking;

import java.time.Instant;
import java.util.*;

public final class BankService {
    private static final class LedgerAccount {
        final String id;
        final String owner;
        long balanceCents;
        final List<Transaction> history = new ArrayList<>();
        LedgerAccount(String id, String owner, long openingCents) {
            this.id = id; this.owner = owner; this.balanceCents = openingCents;
        }
    }

    private final Map<String, LedgerAccount> accounts = new LinkedHashMap<>();
    private long nextTx = 1;

    public void openAccount(String id, String owner, long openingCents) {
        if (id == null || id.isBlank() || owner == null || owner.isBlank()) throw new IllegalArgumentException("ID and owner required");
        if (openingCents < 0) throw new IllegalArgumentException("Opening balance cannot be negative");
        if (accounts.putIfAbsent(id.trim(), new LedgerAccount(id.trim(), owner.trim(), openingCents)) != null) {
            throw new IllegalArgumentException("Duplicate account ID: " + id);
        }
    }

    public long balanceCents(String accountId) { return require(accountId).balanceCents; }

    public void deposit(String accountId, long cents, String note) {
        LedgerAccount acc = require(accountId);
        validateAmount(cents);
        if (Long.MAX_VALUE - acc.balanceCents < cents) throw new IllegalArgumentException("Overflow");
        acc.balanceCents += cents;
        record(acc, Transaction.Type.DEPOSIT, cents, note);
    }

    public void withdraw(String accountId, long cents, String note) {
        LedgerAccount acc = require(accountId);
        validateAmount(cents);
        if (cents > acc.balanceCents) throw new IllegalArgumentException("Insufficient funds");
        acc.balanceCents -= cents;
        record(acc, Transaction.Type.WITHDRAWAL, cents, note);
    }

    public void transfer(String fromId, String toId, long cents, String note) {
        if (Objects.equals(fromId, toId)) throw new IllegalArgumentException("Cannot transfer to same account");
        LedgerAccount from = require(fromId);
        LedgerAccount to = require(toId);
        validateAmount(cents);
        if (cents > from.balanceCents) throw new IllegalArgumentException("Insufficient funds");
        from.balanceCents -= cents;
        to.balanceCents += cents;
        record(from, Transaction.Type.TRANSFER_OUT, cents, note);
        record(to, Transaction.Type.TRANSFER_IN, cents, note);
    }

    public List<Transaction> history(String accountId) {
        return List.copyOf(require(accountId).history);
    }

    private LedgerAccount require(String id) {
        LedgerAccount acc = accounts.get(id);
        if (acc == null) throw new NoSuchElementException("Unknown account: " + id);
        return acc;
    }

    private static void validateAmount(long cents) {
        if (cents <= 0) throw new IllegalArgumentException("Amount must be positive");
    }

    private void record(LedgerAccount acc, Transaction.Type type, long amount, String note) {
        acc.history.add(new Transaction("TX-" + (nextTx++), acc.id, type, amount, acc.balanceCents, note == null ? "" : note, Instant.now()));
    }
}
