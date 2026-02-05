public class Account {
    private int accNo;
    private String accountHolderName;
    private double balance;

    public Account(int accNo, String accountHolderName, double balance) {
        this.accNo = accNo;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    /**
     * Polymorphic constructor - takes a csv of the account data
     *
     * @param accountData i.e. 123456,Joe Bloggs,100.0
     */
    public Account(String accountData) {
        getRelevantParts(accountData);

    }

    public String getRelevantParts(String accountData) {
        String[] accData = accountData.split(",");
        accNo = Integer.parseInt(accData[0]);
        accountHolderName = accData[1];
        balance = Double.parseDouble(accData[2]);
        return accNo + "," + accountHolderName + "," + balance;
    }
    public int getAccNo() {
        return accNo;
    }

    public void setAccNo(int accNo) {
        this.accNo = accNo;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public double withdraw(double amount) {
        balance -= amount;
        return amount;
    }
    @Override
    public String toString() {
        return "Account Number: " + accNo +
                ", Account Holder: " + accountHolderName +
                ", Balance: £" + balance;
    }
}
