package com.chat;

import com.chat.database.UserDAO;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginUI {

    public void show(Stage stage) {

        TextField username = new TextField();

        username.setPromptText( "Username");

        PasswordField password =  new PasswordField();

        password.setPromptText(  "Password");

        Button login =  new Button("Login");

        Button register = new Button("Register");

        Label message =new Label();

        login.setOnAction(e -> {

            boolean ok =
                    UserDAO.login(
                            username.getText(),
                            password.getText()
                    );

            if (ok) {

                new ChatUI(username.getText() ).show(stage);

            } else {

                message.setText( "Invalid login");
            }
        });

        register.setOnAction(e -> {

            boolean ok =
                    UserDAO.register(
                            username.getText(),
                            password.getText()
                    );

            if (ok) {

                message.setText( "Registered successfully");

            } else {

                message.setText("Registration failed");
            }
        });

        VBox root = new VBox(  10,username,password,login,register,message);

        Scene scene =new Scene(root, 300, 250);

        stage.setTitle("Login");

        stage.setScene(scene);

        stage.show();
    }
}