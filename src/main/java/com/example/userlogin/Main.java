package com.example.userlogin;

import java.util.Scanner;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Main {
    public static void main(String[] args) {


//        String[] user = {"user", "user1"};
//        String[] userPassword = {"Password", "Password1"};

//        String url = "jdbc:sqlserver://localhost:1433;databaseName=LoginDB;encrypt=true;trustServerCertificate=true";
//        String dbUser = "sa";
//        String dbPassword = "mypassword1@";

        String url = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        byte attempts = 0;

        Scanner reader = new Scanner(System.in);

//        if (userName.equals(user) && password.equals(userPassword)) {
//            IO.println("login successful");
//        } else {
//            IO.println("login-failed");
//        }

        while (attempts < 3) {

//          IO.println("Please enter your username and password:");
            IO.println("Please enter your username: ");
            String userName = reader.nextLine();
            IO.println("Please enter your password: ");
            String password = reader.nextLine();

            if (userName.isEmpty()) {
                IO.println("username is empty!");
                attempts++;
                continue;
            }

            if (password.isEmpty()) {
                IO.println("password is empty!");
                attempts++;
                continue;
            }

            if (userName.length() < 2 ) {
                IO.println("username must be at least 2 characters!");
                attempts++;
                continue;
            }

            if (password.length() < 2) {
                IO.println("password must be at least 2 characters!");
                attempts++;
                continue;
            }

            boolean hasCapitalLetter = false;

            for (int i = 0; i < password.length(); i++) {
                if (Character.isUpperCase(password.charAt(i))) {
                    hasCapitalLetter = true;
                    break;
                }
            }

            if (!hasCapitalLetter) {
                IO.println("password must contain one uppercase letter!");
                attempts++;
                continue;
            }

            boolean loggedIn = false;

            // OLD (array-based login check - kept)
//            for (int i = 0; i < user.length; i++) {
//                if(userName.equals(user[i]) && password.equals(userPassword[i])) {
//                    loggedIn = true;
//                    break;
//                }
//            }

            loggedIn = DatabaseConnection.checkLogin(url, dbUser, dbPassword, userName, password);

            if(loggedIn) {
                IO.println("login successful!");
                return;
            } else {
                IO.println("login-failed, Please enter your username and password again :(");
                attempts++;
            }


//            if (userName.equals(user) && password.equals(userPassword)) {
//                IO.println("login successful");
//                return; // loop continues without this!!!!
//
//            } else {
//                IO.println("login-failed, Please enter your username and password again :(");
//                attempts++;
//            }

//             else if (userName.equals("") || password.equals("")) { // I didn't use .equals() before I was using == .equals() for strings
//                IO.println("username or password is empty! :o Please try again");
//                attempts++;
        }

        IO.println("ACCESS DENIED");
    }



//        public static boolean checkLogin(String url, String dbUser, String dbPassword, String userName, String password) {
//
//            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
//
//            try (
//                    Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
//                    PreparedStatement stmt = conn.prepareStatement(sql)
//            ) {
//                stmt.setString(1, userName);
//                stmt.setString(2, password);
//
//                ResultSet rs = stmt.executeQuery();
//
//                return rs.next(); // true if user exists
//
//            } catch (SQLException e) {
//                IO.println("Error connecting to database");
//                IO.println(e.getMessage());
//                return false;
//            }
//        }
}

// THE USERNAME MUST BE ENTERED
// IF USERNAME AND PASSWORD IS CORRECT (ALL GOOD)
// IF THEY TYPE THE INFO 3 TIMES SAYS ACCESS DENIED

// SEE IF METHODS CAN BE USED
// SET UP AN ARRAY OF USERNAME AND PASSWORD
// WANT IT TO CHECK USERNAME AND PASSWORD IS THE SAME AT INDEX 0