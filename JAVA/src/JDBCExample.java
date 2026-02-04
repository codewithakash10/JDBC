import java.sql.*;

public class JDBCExample {

    // Database details
    static final String DB_URL = "jdbc:mysql://localhost:3306/EMP";
    static final String USER = "root";
    static final String PASS = "9431";

    public static void main(String[] args) {

        Connection conn = null;
        CallableStatement stmt = null;

        try {
            // Step 1: Load Driver (UPDATED)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            System.out.println("Connecting to database...");
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            // Step 3: Prepare CallableStatement
            System.out.println("Creating statement...");
            stmt = conn.prepareCall("{call getEmpName(?, ?)}");

            // Step 4: Set IN parameter
            int empID = 102;
            stmt.setInt(1, empID);

            // Step 5: Register OUT parameter
            stmt.registerOutParameter(2, Types.VARCHAR);

            // Step 6: Execute stored procedure
            System.out.println("Executing stored procedure...");
            stmt.execute();

            // Step 7: Get OUT parameter
            String empName = stmt.getString(2);

            System.out.println("Emp Name with ID: " + empID + " is " + empName);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Goodbye!");
    }
}
