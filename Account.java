public class Account {

    private int accountID;
    private String accountNumber;
    private String accountType;
    private double balance;
    private String branch;

    // Constructor with database ID and account type
    public Account(int accountID, String accountNumber,
                   String accountType, double balance,
                   String branch) {
        this.accountID = accountID;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.branch = branch;
    }

    // Constructor with database ID
    public Account(int accountID, String accountNumber,
                   double balance, String branch) {
        this(accountID, accountNumber, "", balance, branch);
    }

    // Original constructor
    public Account(String accountNumber, double balance,
                   String branch) {
        this(-1, accountNumber, "", balance, branch);
    }

    public int getAccountID() {
        return accountID;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public String getBranch() {
        return branch;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    protected void deductBalance(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
    @Override
   public String toString() {
    return accountType + " - " + accountNumber;
}
}