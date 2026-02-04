import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class myfile {

    private static final String URL = "jdbc:mysql://localhost:3306/Forjdbc";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "9431";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            Connection connection =
                    DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected successfully");

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter salary: ");
            int salery = sc.nextInt();
            String query =
                    "INSERT INTO comployee (name, age, salery) VALUES (?, ?, ?)";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, salery);


            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Data inserted successfully");
            } else {
                System.out.println("Data not inserted");
            }
            ps.close();
            connection.close();
            sc.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Driver error: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL error: " + e.getMessage());
        }
    }
}
