
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String DRIVERNAME = "oracle.jdbc.driver.OracleDriver";
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String PASSWORD = "your_password";
    private static final String USERNAME = "your_username";

    public static Connection getConnection() {

        Connection con = null;

        try {
            Class.forName(DRIVERNAME);
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("connection established");
        }
        catch (Exception e1) {
            System.out.println("connection not established!!");
            System.out.println(e1);
        }

        return con;
    }
}
