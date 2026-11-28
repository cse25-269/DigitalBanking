
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerDAO {

    public boolean addCustomer(Customer customer) {

        String sql = "INSERT INTO Customers "
                   + "(CustomerID, CustomerName, CompanyName, "
                   + "CustomerPhysicalAddress, CompanyAddress) "
                   + "VALUES (?, ?, ?, ?, ?)";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            return false;
        }

        try (Connection connection = con;
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, customer.getCustomerID());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getCompanyName());
            ps.setString(4, customer.getCustomerPhysicalAddress());
            ps.setString(5, customer.getCompanyAddress());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Customer registration failed!");
            System.out.println(e.getMessage());
            return false;
        }
    }
}