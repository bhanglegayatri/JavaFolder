import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/xe";
    private static final String USER = "lost_found";
    private static final String PASSWORD = "If_pass";

    public static Connection getConnection() throws SQLException{
       return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

