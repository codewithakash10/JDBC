import java.sql.*;
import java.util.Scanner;

public class myfile4{

    private static final String URL = "jdbc:mysql://localhost:3306/Forjdbc";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "9431";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");

            Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connected successfully");

            String query = "INSERT INTO Learner (name, age, salary) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            boolean continueInsert = true;

            while (continueInsert) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter age: ");
                int age = sc.nextInt();

                System.out.print("Enter salary: ");
                int salary = sc.nextInt();
                sc.nextLine();

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setInt(3, salary);

                ps.addBatch();

                System.out.print("Do you want to insert another record? (yes/no): ");
                String response = sc.nextLine();
                if (!response.equalsIgnoreCase("yes")) {
                    continueInsert = false;
                }
            }

            // Execute all inserts in batch
            int[] results = ps.executeBatch();
            System.out.println("Inserted " + results.length + " records successfully.");

            ps.close();
            con.close();
            sc.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }
}
