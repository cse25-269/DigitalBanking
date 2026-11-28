
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionDAO {

    // 1. CREATE TRANSACTION
    public boolean addTransaction(int accountID,
                                  String transactionType,
                                  double amount) {

        String sql = "INSERT INTO Transactions "
                   + "(accountID, transactionType, amount, transactionDate) "
                   + "VALUES (?, ?, ?, GETDATE())";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, accountID);
            pst.setString(2, transactionType);
            pst.setDouble(3, amount);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding transaction: " + e.getMessage());
            return false;
        }
    }

    // 2. READ TRANSACTIONS
    public List<Map<String, Object>> getTransactions(int accountID) {

        List<Map<String, Object>> transactions = new ArrayList<>();

        String sql = "SELECT * FROM Transactions WHERE accountID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, accountID);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    Map<String, Object> transaction = new HashMap<>();

                    transaction.put("transactionID",
                        rs.getInt("transactionID"));

                    transaction.put("accountID",
                        rs.getInt("accountID"));

                    transaction.put("transactionType",
                        rs.getString("transactionType"));

                    transaction.put("amount",
                        rs.getBigDecimal("amount"));

                    transaction.put("transactionDate",
                        rs.getTimestamp("transactionDate"));

                    transactions.add(transaction);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving transactions: " + e.getMessage());
        }

        return transactions;
    }

    // 3. UPDATE TRANSACTION
    public boolean updateTransaction(int transactionID,
                                     String transactionType,
                                     double amount) {

        String sql = "UPDATE Transactions "
                   + "SET transactionType = ?, amount = ? "
                   + "WHERE transactionID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, transactionType);
            pst.setDouble(2, amount);
            pst.setInt(3, transactionID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error updating transaction: " + e.getMessage());
            return false;
        }
    }

    // 4. DELETE TRANSACTION
    public boolean deleteTransaction(int transactionID) {

        String sql = "DELETE FROM Transactions WHERE transactionID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, transactionID);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting transaction: " + e.getMessage());
            return false;
        }
    }
}
