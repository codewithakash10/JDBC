package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";
    private static final String PASSWORD = "9431"; // your MySQL password

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully ✅");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found ❌");
        } catch (SQLException e) {
            System.out.println("Connection failed ❌");
            e.printStackTrace();
        }
        return con;
    }
}
