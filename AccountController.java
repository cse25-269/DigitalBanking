
import javax.swing.*;
import java.util.List;

public class AccountController {

    private AccountView accountView;
    private String customerID;
    private AccountDAO accountDAO;

    public AccountController(AccountView accountView, String customerID) {

        this.accountView = accountView;
        this.customerID = customerID;
        this.accountDAO = new AccountDAO();

        accountView.getDepositButton().addActionListener(e -> deposit());
        accountView.getWithdrawButton().addActionListener(e -> withdraw());
        accountView.getInterestButton().addActionListener(e -> calculateInterest());

        accountView.getAccountSelector().addActionListener(e -> {
            updateDisplayedBalance();
        });

        loadAccounts();
    }

    private void loadAccounts() {

        List<Account> accounts =
            accountDAO.getAccountsByCustomer(customerID);

        accountView.setAccounts(accounts);

        if (accounts.isEmpty()) {
            JOptionPane.showMessageDialog(accountView,
                "No accounts found for this customer.");
        } else {
            updateDisplayedBalance();
        }
    }

    private void updateDisplayedBalance() {

        Account account = accountView.getSelectedAccount();

        if (account != null) {
            accountView.setBalance(account.getBalance());
        }
    }

    private void deposit() {

        Account account = accountView.getSelectedAccount();

        if (account == null) {
            JOptionPane.showMessageDialog(accountView,
                "Please select an account.");
            return;
        }

        try {
            double amount = Double.parseDouble(accountView.getAmount());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(accountView,
                    "Enter a valid amount.");
                return;
            }

            double newBalance = account.getBalance() + amount;

            if (accountDAO.updateBalance(
                    account.getAccountNumber(), newBalance)) {

                account.setBalance(newBalance);
                accountView.setBalance(newBalance);

                JOptionPane.showMessageDialog(accountView,
                    "Deposit successful!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(accountView,
                "Please enter a valid number.");
        }
    }

    private void withdraw() {

        Account account = accountView.getSelectedAccount();

        if (account == null) {
            JOptionPane.showMessageDialog(accountView,
                "Please select an account.");
            return;
        }

        if ("Savings".equalsIgnoreCase(account.getAccountType())) {
            JOptionPane.showMessageDialog(accountView,
                "Withdrawals are not allowed on Savings accounts.");
            return;
        }

        try {
            double amount = Double.parseDouble(accountView.getAmount());

            if (amount <= 0 || amount > account.getBalance()) {
                JOptionPane.showMessageDialog(accountView,
                    "Invalid amount or insufficient funds.");
                return;
            }

            double newBalance = account.getBalance() - amount;

            if (accountDAO.updateBalance(
                    account.getAccountNumber(), newBalance)) {

                account.setBalance(newBalance);
                accountView.setBalance(newBalance);

                JOptionPane.showMessageDialog(accountView,
                    "Withdrawal successful!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(accountView,
                "Please enter a valid number.");
        }
    }

    private void calculateInterest() {

        Account account = accountView.getSelectedAccount();

        if (account == null) {
            JOptionPane.showMessageDialog(accountView,
                "Please select an account.");
            return;
        }

        String accountType = account.getAccountType();

        if (!accountType.equalsIgnoreCase("SavingsAccount")
                && !accountType.equalsIgnoreCase("Savings")
                && !accountType.equalsIgnoreCase("InvestmentAccount")
                && !accountType.equalsIgnoreCase("Investment")) {

            JOptionPane.showMessageDialog(accountView,
                "This account does not earn interest.");
            return;
        }

        double oldBalance = account.getBalance();

        double rate;

        if (accountType.equalsIgnoreCase("InvestmentAccount")
                || accountType.equalsIgnoreCase("Investment")) {
            rate = 5.0;
        } else {
            rate = 0.05;
        }

        double interest = oldBalance * rate / 100;
        double newBalance = oldBalance + interest;

        if (accountDAO.updateBalance(
                account.getAccountNumber(), newBalance)) {

            account.setBalance(newBalance);
            accountView.setBalance(newBalance);

            JOptionPane.showMessageDialog(accountView,
                String.format(
                    "Interest paid successfully!\n\n"
                    + "Interest: BWP %.2f\n"
                    + "New Balance: BWP %.2f",
                    interest, newBalance
                ));

        } else {
            JOptionPane.showMessageDialog(accountView,
                "Interest payment failed. Please try again.");
        }
    }
}
