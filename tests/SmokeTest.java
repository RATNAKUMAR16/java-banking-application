public final class SmokeTest {
    public static void main(String[] args) {
        Account account = new Account(1000); account.deposit(200); account.withdraw(300);
        assert account.balanceCents() == 900;
        try { account.withdraw(901); throw new AssertionError("expected overdraft rejection"); }
        catch (IllegalArgumentException expected) { }
    }
}
