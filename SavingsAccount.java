
public class SavingsAccount extends Account implements InterestCalculate {

    private double interestRate = 0.05;

    public SavingsAccount(String accountNumber, double balance, String branch) {
        super(accountNumber, balance, branch);
    }

    public double calculateInterest() {
        return getBalance() * interestRate;
    }
}
