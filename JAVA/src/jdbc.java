import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.CallableStatement;
import java.sql.Types;

public class jdbc{

    private static final String URL = "jdbc:mysql://localhost:3306/Forjdbc";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "9431";

    public static void main(String[] args) {

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded");

            // Create Connection
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database Connected");

            // CallableStatement
            CallableStatement cs =
                    con.prepareCall("{call getAccountDetails(?, ?, ?, ?)}");

            // IN parameter
            cs.setInt(1, 1);

            // OUT parameters
            cs.registerOutParameter(2, Types.INTEGER);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.registerOutParameter(4, Types.DOUBLE);

            // Execute
            cs.execute();

            // Get results
            System.out.println("Account No : " + cs.getInt(2));
            System.out.println("Name       : " + cs.getString(3));
            System.out.println("Balance    : " + cs.getDouble(4));

            cs.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
