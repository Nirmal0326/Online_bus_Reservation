package com.Manager;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    
    private static String url = "jdbc:mysql://localhost:3306/Bus_Reservation_System"; // Fixed typo in "jdbc"
    private static String userName = "root";
    private static String password = "12345";
    private static Connection con;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver"); // Fixed typo in driver class
            con = DriverManager.getConnection(url, userName, password);
        } catch (Exception e) {
            System.out.println("Database connection is not successful");
            e.printStackTrace(); // Added for more debugging details
        }

        return con;
    }
}
