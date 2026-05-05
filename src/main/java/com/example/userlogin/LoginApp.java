package com.example.userlogin;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginApp extends Application {

    private byte attempts = 0;

    @Override
    public void start(Stage stage) {

        String url = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        TextField username = new TextField();
        username.setPromptText("Username");

        TextField password = new TextField();
        password.setPromptText("Password");

        Button loginBtn = new Button("Login");
        Label message = new Label();

        loginBtn.setOnAction(e -> {
            String userName  = username.getText();
            String passWord = password.getText();

            if (attempts >= 3) {
                message.setText("Login Failed");
                loginBtn.setDisable(true);
                return;
            }

            if (userName.isEmpty()) {
                message.setText("Username is empty!");
                attempts++;
                return;
            }

            if (passWord.isEmpty()) {
                message.setText("Password is empty!");
                attempts++;
                return;
            }

            if (userName.length() < 2) {
                message.setText("Username must be at least 2 characters!");
                attempts++;
                return;
            }

            if (passWord.length() < 2) {
                message.setText("Password must be at least 2 characters!");
                attempts++;
                return;
            }

            boolean hasCapitalLetter = false;

            for (int i = 0; i < passWord.length(); i++) {
                if (Character.isUpperCase(passWord.charAt(i))) {
                    hasCapitalLetter = true;
                    break;
                }
            }

            if (!hasCapitalLetter) {
                message.setText("Password must contain one uppercase letter!");
                attempts++;
                return;
            }

            if (DatabaseConnection.checkLogin(url, dbUser, dbPassword, userName, passWord)) {
                message.setText("Login successful!");
                loginBtn.setDisable(true);
            } else {
                attempts++;
                message.setText("Login failed. Attempts left: " + (3 - attempts));
            }

            if (attempts >= 3) {
                message.setText("ACCESS DENIED");
                loginBtn.setDisable(true);
            }
        });

        VBox layout = new VBox(10);
        layout.getChildren().addAll(
                new Label("Username:"),
                username,
                new Label("Password:"),
                password,
                loginBtn,
                message
        );

        Scene scene = new Scene(layout, 300, 220);

        stage.setTitle("Login system");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

//    public static boolean checkLogin(String url, String dbUser, String dbPassword, String userName, String password) {
//
//        return Main.loggedIn(url, dbUser, dbPassword, userName, password);
//    }

}

