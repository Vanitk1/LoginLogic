package com.example.userlogin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseConnection {

    public static boolean checkLogin(String url, String dbUser, String dbPassword, String userName, String password) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (
                Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, userName);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            IO.println("Error connecting to database");
            IO.println(e.getMessage());
            return false;
        }
    }
}