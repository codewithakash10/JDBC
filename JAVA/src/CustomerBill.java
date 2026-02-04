import java.sql.*;
import java.util.Scanner;

public class CustomerBill {

    static final String DB_URL =
            "jdbc:mysql://localhost:3306/billingdb";
    static final String USER = "root";
    static final String PASS = "9431";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(DB_URL, USER, PASS);

            System.out.println("Connected to database");

            // Input
            System.out.print("Enter Customer ID: ");
            int cid = sc.nextInt();

            // Call stored procedure
            CallableStatement cs =
                    con.prepareCall("{ call calculate_bill(?, ?) }");

            cs.setInt(1, cid);                 // IN parameter
            cs.registerOutParameter(2, Types.INTEGER); // OUT parameter

            cs.execute();

            // Get OUTPUT
            int bill = cs.getInt(2);

            System.out.println("Customer Bill Amount = ₹" + bill);

            cs.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
