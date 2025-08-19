public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 1000;

    public SavingsAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            super.withdraw(amount);
        } else {
            transactions.add("Withdrawal failed: Min balance must be " + MIN_BALANCE);
        }
    }
}
