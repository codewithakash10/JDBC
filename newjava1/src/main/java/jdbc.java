import java.sql.*;

public class jdbc {

    private static final String URL =
            "jdbc:mysql://localhost:3306/Forjdbc";

    private static final String USERNAME = "root";   // change if needed
    private static final String PASSWORD = "9431";

    public static void main(String[] args) {

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            // Create Connection
            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected successfully");

            // Create Statement
            Statement statement = con.createStatement();

            // SQL Query
            String query =
                    "INSERT INTO Learner(id,name, age, salary) VALUES (1,'raj', 34, 1000)";

            int affectedRows = statement.executeUpdate(query);

            if (affectedRows > 0) {
                System.out.println("Inserted data successfully");
            } else {
                System.out.println("Data not inserted");
            }

            // Close resources
            statement.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
}
