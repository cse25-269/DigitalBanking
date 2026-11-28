import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {

    public static void createTables() {

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // Customers table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS Customers (" +
                "customerID TEXT PRIMARY KEY, " +
                "customerName TEXT NOT NULL, " +
                "customerPhysicalAddress TEXT, " +
                "companyName TEXT, " +
                "companyAddress TEXT)"
            );

            // Users table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS Users (" +
                "userID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL, " +
                "fullName TEXT, " +
                "customerID TEXT, " +
                "FOREIGN KEY (customerID) REFERENCES Customers(customerID))"
            );

            // Accounts table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS Accounts (" +
                "accountID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "CustomerID TEXT NOT NULL, " +
                "accountNumber TEXT UNIQUE NOT NULL, " +
                "accountType TEXT NOT NULL, " +
                "balance REAL NOT NULL DEFAULT 0, " +
                "branch TEXT, " +
                "FOREIGN KEY (CustomerID) REFERENCES Customers(customerID))"
            );

            // Transactions table
            stmt.execute(
                "CREATE TABLE IF NOT EXISTS Transactions (" +
                "transactionID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "accountID INTEGER NOT NULL, " +
                "transactionType TEXT NOT NULL, " +
                "amount REAL NOT NULL, " +
                "transactionDate TEXT DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (accountID) REFERENCES Accounts(accountID))"
            );

            System.out.println("SQLite tables created successfully!");

        } catch (SQLException e) {
            System.out.println("Database setup failed: " + e.getMessage());
        }
    }
}