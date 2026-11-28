import javax.swing.*;

public class LoginController {

    private LoginView loginView;
    private JFrame frame;

    public LoginController(JFrame frame, LoginView loginView) {

        this.frame = frame;
        this.loginView = loginView;

        loginView.getLoginButton().addActionListener(e -> login());

        loginView.getRegisterButton().addActionListener(e -> openRegistration());
    }

    private void login() {

        String username = loginView.getUsername();
        String password = loginView.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(frame,
                "Please enter your username and password.");
            return;
        }

        UserDAO userDAO = new UserDAO();
        String customerID = userDAO.getCustomerID(username, password);

        if (customerID != null) {

            JOptionPane.showMessageDialog(frame, "Login successful!");

            AccountView accountView = new AccountView();

            AccountController accountController =
                new AccountController(accountView, customerID);

            frame.setContentPane(accountView);
            frame.setTitle("Banking System - Account");
            frame.revalidate();
            frame.repaint();

        } else {
            JOptionPane.showMessageDialog(frame,
                "Invalid username or password.");
        }
    }

    private void openRegistration() {

        RegistrationView registrationView = new RegistrationView();

        registrationView.getBackButton().addActionListener(e -> {
            frame.setContentPane(loginView);
            frame.setTitle("Banking System - Login");
            frame.revalidate();
            frame.repaint();
        });

        frame.setContentPane(registrationView);
        frame.setTitle("Customer Registration");
        frame.revalidate();
        frame.repaint();
    }
}