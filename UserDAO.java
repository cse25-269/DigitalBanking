import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // Login verification
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM Users "
                   + "WHERE Username = ? AND Password = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, username);
                stmt.setString(2, password);

                try (ResultSet rs = stmt.executeQuery()) {
                    return rs.next();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Retrieve logged-in customer's ID
    public String getCustomerID(String username, String password) {

        String sql = "SELECT CustomerID FROM Users "
                   + "WHERE Username = ? AND Password = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, username);
                stmt.setString(2, password);

                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {
                        return rs.getString("CustomerID");
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}