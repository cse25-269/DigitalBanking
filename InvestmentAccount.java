
public class InvestmentAccount extends Account implements InterestCalculate {

    private double openingBalance = 500;
    private double interestRate = 5.0;

    public InvestmentAccount(String accountNumber, double balance, String branch) {
        super(accountNumber, balance, branch);
    }

    public double calculateInterest() {
        return openingBalance * interestRate / 100;
    }

    public void Withdraw(double amount) {
        deductBalance(amount);
    }
}
