
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AccountView extends JPanel {

    private JLabel balanceLabel;
    private JTextField amountField;
    private JButton depositButton;
    private JButton withdrawButton;
    private JButton interestButton;
    private JComboBox<Account> accountSelector;

    public AccountView() {

        setLayout(new GridBagLayout());
        setBackground(new Color(240, 244, 248));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));

        JLabel title = new JLabel("BANK ACCOUNT");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        accountSelector = new JComboBox<>();
        accountSelector.setMaximumSize(new Dimension(250, 35));

        balanceLabel = new JLabel("Balance: BWP 0.00");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        amountField = new JTextField(20);
        amountField.setMaximumSize(new Dimension(250, 35));
        amountField.setBorder(
            BorderFactory.createTitledBorder("Enter amount")
        );

        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        interestButton = new JButton("Calculate Interest");

        depositButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        withdrawButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        interestButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        depositButton.setMaximumSize(new Dimension(250, 40));
        withdrawButton.setMaximumSize(new Dimension(250, 40));
        interestButton.setMaximumSize(new Dimension(250, 40));

        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(new JLabel("Select Account:"));
        panel.add(accountSelector);
        panel.add(Box.createVerticalStrut(20));
        panel.add(balanceLabel);
        panel.add(Box.createVerticalStrut(25));
        panel.add(amountField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(depositButton);
        panel.add(Box.createVerticalStrut(12));
        panel.add(withdrawButton);
        panel.add(Box.createVerticalStrut(12));
        panel.add(interestButton);

        add(panel);
    }

    public void setAccounts(List<Account> accounts) {
        accountSelector.removeAllItems();

        for (Account account : accounts) {
            accountSelector.addItem(account);
        }
    }

    public Account getSelectedAccount() {
        return (Account) accountSelector.getSelectedItem();
    }

    public JComboBox<Account> getAccountSelector() {
        return accountSelector;
    }

    public String getAmount() {
        return amountField.getText();
    }

    public void setBalance(double balance) {
        balanceLabel.setText(
            String.format("Balance: BWP %.2f", balance)
        );
    }

    public JButton getDepositButton() {
        return depositButton;
    }

    public JButton getWithdrawButton() {
        return withdrawButton;
    }

    public JButton getInterestButton() {
        return interestButton;
    }
}
