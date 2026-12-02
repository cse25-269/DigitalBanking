import javax.swing.*;

public class App {

    public static void main(String[] args) {

        // Create SQLite database tables
        DatabaseSetup.createTables();

        SwingUtilities.invokeLater(() -> {

            // Create application window
            JFrame frame = new JFrame("Banking System");

            // Create login screen
            LoginView loginView = new LoginView();

            // Initialise login controller
            LoginController loginController =
                new LoginController(frame, loginView);

            // Display login screen
            frame.setContentPane(loginView);

            frame.setSize(500, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

            // Show application
            frame.setVisible(true);
        });
    }
}
