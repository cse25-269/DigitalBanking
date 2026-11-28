
public class ChequeAccount extends Account {

    public ChequeAccount(String accountNumber, double balance, String branch) {
        super(accountNumber, balance, branch);
    }

    public void Withdraw(double amount) {
        deductBalance(amount);
    }
}
