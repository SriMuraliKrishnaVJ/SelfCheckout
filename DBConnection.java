package Selfcheckout_Pos;


import java.sql.*;

public class DBConnection {

    static final String URL = "jdbc:mysql://localhost:3306/selfcheckout_pos";
    static final String USER = "root"; 
    static final String PASSWORD = "password"; 

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

