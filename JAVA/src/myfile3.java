import java.sql.*;

public class myfile3   {

    private static final String URL = "jdbc:mysql://localhost:3306/Forjdbc";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "9431";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected successfully");

            String query = "SELECT * FROM Learner";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("ID  NAME   AGE  SALARY");
            System.out.println("-----------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                int salary = rs.getInt("salary");

                System.out.println(id + "  " + name + "  " + age + "  " + salary);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
}
