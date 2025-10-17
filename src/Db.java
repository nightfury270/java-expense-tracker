import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {
    // TODO: change to your credentials
    private static final String URL  = "jdbc:mysql://localhost:3306/expensetracker";
    private static final String USER = "root";
    private static final String PASS = "password";

    public static Connection get() throws SQLException {
        // MySQL 8 driver class is auto-registered if on classpath
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
