import java.sql.*;

public class myfile1 {

    private static final String URL = "jdbc:mysql://localhost:3306/Forjdbc";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "9431";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected successfully");

            String query = "INSERT INTO Learner (name, age, salary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "raj");
            ps.setInt(2, 34);
            ps.setInt(3, 1000);

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Inserted data successfully");
            } else {
                System.out.println("Data not inserted");
            }

            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
}
