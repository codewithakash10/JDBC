import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.CallableStatement;
import java.sql.Types;

public class myfile2 {

    private static final String URL = "jdbc:mysql://localhost:3306/Forjdbc";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "9431";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    URL, USERNAME, PASSWORD);

            CallableStatement cs =
                    con.prepareCall("{call getAccountDetails(?, ?, ?, ?)}");

            cs.setInt(1, 1);

            cs.registerOutParameter(2, Types.INTEGER);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.registerOutParameter(4, Types.DOUBLE);

            cs.execute();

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
