package com.chat;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        new LoginUI().show(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}

//.\mvnw.cmd exec:java "-Dexec.mainClass=com.chat.server.Server"
//  .\mvnw.cmd javafx:run