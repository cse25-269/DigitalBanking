import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    // 1. Add Account
    public boolean addAccount(String customerID,
                              String accountType,
                              Account account) {

        String sql = "INSERT INTO Accounts "
                   + "(CustomerID, accountNumber, accountType, balance, branch) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, customerID);
                pst.setString(2, account.getAccountNumber());
                pst.setString(3, accountType);
                pst.setDouble(4, account.getBalance());
                pst.setString(5, account.getBranch());

                return pst.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error adding account: " + e.getMessage());
            return false;
        }
    }

    // 2. Retrieve one Account
    public Account getAccount(String accountNumber) {

        String sql = "SELECT * FROM Accounts WHERE accountNumber = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, accountNumber);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {
                        return new Account(
                            rs.getInt("accountID"),
                            rs.getString("accountNumber"),
                            rs.getString("accountType"),
                            rs.getDouble("balance"),
                            rs.getString("branch")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving account: " + e.getMessage());
        }

        return null;
    }

    // 3. Retrieve all accounts belonging to a customer
    public List<Account> getAccountsByCustomer(String customerID) {

        List<Account> accounts = new ArrayList<>();

        String sql = "SELECT * FROM Accounts WHERE CustomerID = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return accounts;

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, customerID);

                try (ResultSet rs = pst.executeQuery()) {

                    while (rs.next()) {
                        Account account = new Account(
                            rs.getInt("accountID"),
                            rs.getString("accountNumber"),
                            rs.getString("accountType"),
                            rs.getDouble("balance"),
                            rs.getString("branch")
                        );

                        accounts.add(account);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving customer accounts: "
                               + e.getMessage());
        }

        return accounts;
    }

    // 4. Update Account Balance
    public boolean updateBalance(String accountNumber, double balance) {

        String sql = "UPDATE Accounts SET balance = ? WHERE accountNumber = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setDouble(1, balance);
                pst.setString(2, accountNumber);

                return pst.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error updating balance: " + e.getMessage());
            return false;
        }
    }
    
public boolean payInterest(String accountNumber) {

    Account account = getAccount(accountNumber);

    if (account == null) {
        return false;
    }

    double rate;

    if (account.getAccountType().equalsIgnoreCase("InvestmentAccount")) {
        rate = 5.0;
    } 
    else if (account.getAccountType().equalsIgnoreCase("SavingsAccount")) {
        rate = 0.05;
    } 
    else {
        return false;
    }

    double interest = account.getBalance() * (rate / 100);
    double newBalance = account.getBalance() + interest;

    return updateBalance(accountNumber, newBalance);
}


    // 5. Delete Account
    public boolean deleteAccount(String accountNumber) {

        String sql = "DELETE FROM Accounts WHERE accountNumber = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, accountNumber);

                return pst.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error deleting account: " + e.getMessage());
            return false;
        }
    }
}
