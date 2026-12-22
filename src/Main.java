public final class Main {
    private Main() { }
    public static void main(String[] args) {
        Account account = new Account(10_000);
        account.deposit(2_500); account.withdraw(1_250);
        System.out.printf("Example balance: $%d.%02d%n", account.balanceCents()/100, account.balanceCents()%100);
    }
}
