
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        String url = "jdbc:sqlserver://localhost:1433;"
                   + "databaseName=DigitalBankingDB;"
                   + "encrypt=true;"
                   + "trustServerCertificate=true;"
                   + "integratedSecurity=true;";

        try {

            Connection con = DriverManager.getConnection(url);

            System.out.println("Database connected successfully!");

            return con;

        } catch (SQLException e) {

            System.out.println("Connection failed!");
            System.out.println(e.getMessage());

            return null;
        }
    }
}

      