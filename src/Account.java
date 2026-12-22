public final class Account {
    private long balanceCents;
    public Account(long openingCents) {
        if (openingCents < 0) throw new IllegalArgumentException("opening balance cannot be negative");
        balanceCents = openingCents;
    }
    public long balanceCents() { return balanceCents; }
    public void deposit(long cents) {
        if (cents <= 0 || Long.MAX_VALUE - balanceCents < cents) throw new IllegalArgumentException("invalid deposit");
        balanceCents += cents;
    }
    public void withdraw(long cents) {
        if (cents <= 0 || cents > balanceCents) throw new IllegalArgumentException("invalid withdrawal");
        balanceCents -= cents;
    }
}
