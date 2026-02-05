public class SavingsAccount extends Account {
    private double interest;

    public SavingsAccount(int accNo, String accountHolderName, double balance, double interest) {
        super(accNo, accountHolderName, balance);
        this.interest = interest;
    }

    public SavingsAccount(String accData, double interest) {
        super(accData);
        this.interest = interest;
    }

    @Override
    public String toString() {
        return super.toString() + " Interest: " + interest;
    }
}
