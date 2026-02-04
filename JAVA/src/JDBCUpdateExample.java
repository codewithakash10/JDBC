import java.sql.*;
import java.util.Scanner;

public class JDBCUpdateExample {

    static final String DB_URL =
            "jdbc:mysql://localhost:3306/companydb";
    static final String USER = "root";
    static final String PASS = "9431";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");


            Connection con =
                    DriverManager.getConnection(DB_URL, USER, PASS);

            System.out.println("Connected to database");


            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();


            CallableStatement cs =
                    con.prepareCall("{call update_salary(?, ?)}");

            cs.setInt(1, id);
            cs.setDouble(2, salary);

            int rows = cs.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee not found!");
            }

            cs.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
