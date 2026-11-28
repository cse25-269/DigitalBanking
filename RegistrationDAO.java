
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

public class RegistrationDAO {

    public boolean registerCustomer(
            String customerID,
            String customerName,
            String address,
            String companyName,
            String companyAddress,
            String username,
            String password,
            String accountType) {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            return false;
        }

        try {

            con.setAutoCommit(false);

            // 1. Insert Customer
            String customerSQL =
                "INSERT INTO Customers "
                + "(customerID, customerName, "
                + "customerPhysicalAddress, companyName, "
                + "companyAddress) "
                + "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps =
                    con.prepareStatement(customerSQL)) {

                ps.setString(1, customerID);
                ps.setString(2, customerName);
                ps.setString(3, address);
                ps.setString(4, companyName);
                ps.setString(5, companyAddress);

                ps.executeUpdate();
            }

            // 2. Insert User/Login Details
            String userSQL =
                "INSERT INTO Users "
                + "(username, password, fullName, customerID) "
                + "VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps =
                    con.prepareStatement(userSQL)) {

                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, customerName);
                ps.setString(4, customerID);

                ps.executeUpdate();
            }

            // 3. Generate Account Number
            String accountNumber =
                "ACC" + UUID.randomUUID()
                .toString().replace("-", "")
                .substring(0, 12).toUpperCase();

            // 4. Set Initial Balance
            double initialBalance = 0.00;

            if (accountType.equalsIgnoreCase("Investment")) {
                initialBalance = 500.00;
            }

            // 5. Automatically assign Gaborone Branch
            String branch = "Gaborone";

            // 6. Insert Account
            String accountSQL =
                "INSERT INTO Accounts "
                + "(CustomerID, accountNumber, "
                + "accountType, balance, branch) "
                + "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps =
                    con.prepareStatement(accountSQL)) {

                ps.setString(1, customerID);
                ps.setString(2, accountNumber);
                ps.setString(3, accountType);
                ps.setDouble(4, initialBalance);
                ps.setString(5, branch);

                ps.executeUpdate();
            }

            // 7. Commit all three records
            con.commit();

            System.out.println(
                "Customer, user and account registered successfully."
            );

            System.out.println(
                "Account Number: " + accountNumber
            );

            System.out.println(
                "Account Type: " + accountType
            );

            System.out.println(
                "Branch: " + branch
            );

            System.out.println(
                "Initial Balance: BWP " + initialBalance
            );

            return true;

        } catch (SQLException e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println(
                "Registration failed: " + e.getMessage()
            );

            return false;

        } finally {

            try {
                con.setAutoCommit(true);
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
