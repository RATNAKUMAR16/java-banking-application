package io.github.ratnakumar16.banking;

import java.time.Instant;

public record Transaction(String id, String accountId, Type type, long amountCents, long balanceAfterCents, String note, Instant timestamp) {
    public enum Type { DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT }
}
