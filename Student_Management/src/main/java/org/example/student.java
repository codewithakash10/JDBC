import java.sql.*;
import java.util.Scanner;

public class student {

    static final String URL = "jdbc:mysql://localhost:3306/school";
    static final String USER = "root";
    static final String PASS = "";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    // CONNECT
    static void connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(URL, USER, PASS);
        System.out.println("Database Connected!");
    }

    // ADD (Hard Coded Data)
    static void add() throws Exception {

        PreparedStatement ps =
                con.prepareStatement(
                        "INSERT INTO student(name,age,marks) VALUES(?,?,?)");

        ps.setString(1, "akash  ");
        ps.setInt(2, 20);
        ps.setDouble(3, 85.5);
        ps.executeUpdate();

        ps.setString(1, "Amit");
        ps.setInt(2, 21);
        ps.setDouble(3, 88);
        ps.executeUpdate();

        ps.setString(1, "Neha");
        ps.setInt(2, 19);
        ps.setDouble(3, 91);
        ps.executeUpdate();

        System.out.println("Records Inserted Successfully!");
    }

    // SHOW
    static void show() throws Exception {

        ResultSet rs = con.createStatement()
                .executeQuery("SELECT * FROM student");

        System.out.println("\nID\tNAME\tAGE\tMARKS");

        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + "\t" +
                            rs.getString(2) + "\t" +
                            rs.getInt(3) + "\t" +
                            rs.getDouble(4)
            );
        }
    }

    // UPDATE
    static void update() throws Exception {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("New Name: ");
        String n = sc.next();

        System.out.print("New Age: ");
        int a = sc.nextInt();

        System.out.print("New Marks: ");
        double m = sc.nextDouble();

        PreparedStatement ps =
                con.prepareStatement(
                        "UPDATE student SET name=?,age=?,marks=? WHERE id=?");

        ps.setString(1, n);
        ps.setInt(2, a);
        ps.setDouble(3, m);
        ps.setInt(4, id);

        ps.executeUpdate();
        System.out.println("Record Updated!");
    }

    // DELETE
    static void delete() throws Exception {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        PreparedStatement ps =
                con.prepareStatement("DELETE FROM student WHERE id=?");

        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Record Deleted!");
    }

    // MAIN
    public static void main(String[] args) throws Exception {

        connect();

        while (true) {
            System.out.println("\n1 Add");
            System.out.println("2 Show");
            System.out.println("3 Update");
            System.out.println("4 Delete");
            System.out.println("5 Exit");

            System.out.print("Choice: ");
            int ch = sc.nextInt();

            if (ch == 1) add();
            else if (ch == 2) show();
            else if (ch == 3) update();
            else if (ch == 4) delete();
            else break;
        }
    }
}