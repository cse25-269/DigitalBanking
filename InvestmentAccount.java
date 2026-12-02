
public class InvestmentAccount extends Account implements InterestCalculate {

    private double interestRate = 5.0;

    public InvestmentAccount(String accountNumber, double balance, String branch) {
        super(accountNumber, balance, branch);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    public void Withdraw(double amount) {
        deductBalance(amount);
    }
}

