
import javax.swing.*;
import java.awt.*;

public class RegistrationView extends JPanel {

    private JTextField customerIDField;
    private JTextField fullNameField;
    private JTextField addressField;
    private JTextField companyNameField;
    private JTextField companyAddressField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private JComboBox<String> accountTypeCombo;

    private JButton registerButton;
    private JButton backButton;

    public RegistrationView() {

        setLayout(new GridBagLayout());
        setBackground(new Color(240, 244, 248));

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 12));
        form.setBorder(BorderFactory.createEmptyBorder(
            25, 30, 25, 30
        ));
        form.setBackground(Color.WHITE);

        JLabel title = new JLabel("CUSTOMER REGISTRATION");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        customerIDField = new JTextField(15);
        fullNameField = new JTextField(15);
        addressField = new JTextField(15);
        companyNameField = new JTextField(15);
        companyAddressField = new JTextField(15);
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);

        accountTypeCombo = new JComboBox<>(
            new String[] {
                "Select Account Type",
                "Savings",
                "Investment",
                "Cheque"
            }
        );

        form.add(new JLabel("Customer ID:"));
        form.add(customerIDField);

        form.add(new JLabel("Full Name:"));
        form.add(fullNameField);

        form.add(new JLabel("Physical Address:"));
        form.add(addressField);

        form.add(new JLabel("Company Name:"));
        form.add(companyNameField);

        form.add(new JLabel("Company Address:"));
        form.add(companyAddressField);

        form.add(new JLabel("Account Type:"));
        form.add(accountTypeCombo);

        form.add(new JLabel("Username:"));
        form.add(usernameField);

        form.add(new JLabel("Password:"));
        form.add(passwordField);

        registerButton = new JButton("Register Customer");
        backButton = new JButton("Back to Login");

        form.add(registerButton);
        form.add(backButton);

        JPanel container = new JPanel(new BorderLayout(10, 20));
        container.setBackground(Color.WHITE);
        container.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        container.add(title, BorderLayout.NORTH);
        container.add(form, BorderLayout.CENTER);

        registerButton.addActionListener(e -> {

            String customerID = customerIDField.getText().trim();
            String customerName = fullNameField.getText().trim();
            String address = addressField.getText().trim();
            String companyName = companyNameField.getText().trim();
            String companyAddress = companyAddressField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(
                passwordField.getPassword()
            );

            String accountType = (String)
                accountTypeCombo.getSelectedItem();

            // Basic validation
            if (customerID.isEmpty()
                    || customerName.isEmpty()
                    || address.isEmpty()
                    || username.isEmpty()
                    || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all required fields."
                );

                return;
            }

            // Account type validation
            if (accountType.equals("Select Account Type")) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please select an account type."
                );

                return;
            }

            // Cheque account requires employment details
            if (accountType.equals("Cheque")) {

                if (companyName.isEmpty()
                        || companyAddress.isEmpty()) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Cheque accounts require a company name "
                        + "and company address."
                    );

                    return;
                }
            }

            RegistrationDAO dao = new RegistrationDAO();

            boolean success = dao.registerCustomer(
                customerID,
                customerName,
                address,
                companyName,
                companyAddress,
                username,
                password,
                accountType
            );

            if (success) {

                String message =
                    "Customer registered successfully!\n"
                    + "Account Type: " + accountType
                    + "\nBranch: Gaborone";

                if (accountType.equals("Investment")) {
                    message += "\nInitial Deposit: BWP 500.00";
                }

                JOptionPane.showMessageDialog(
                    this,
                    message
                );

                // Clear fields after successful registration
                customerIDField.setText("");
                fullNameField.setText("");
                addressField.setText("");
                companyNameField.setText("");
                companyAddressField.setText("");
                usernameField.setText("");
                passwordField.setText("");

                accountTypeCombo.setSelectedIndex(0);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Registration failed.\n"
                    + "Check the details and database."
                );
            }
        });

        add(container);
    }

    public JTextField getCustomerIDField() {
        return customerIDField;
    }

    public JTextField getFullNameField() {
        return fullNameField;
    }

    public JTextField getAddressField() {
        return addressField;
    }

    public JTextField getCompanyNameField() {
        return companyNameField;
    }

    public JTextField getCompanyAddressField() {
        return companyAddressField;
    }

    public JTextField getUsernameField() {
        return usernameField;
    }

    public JPasswordField getPasswordField() {
        return passwordField;
    }

    public JComboBox<String> getAccountTypeCombo() {
        return accountTypeCombo;
    }

    public JButton getRegisterButton() {
        return registerButton;
    }

    public JButton getBackButton() {
        return backButton;
    }
}
