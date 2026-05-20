package com.chat;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ChatUI {

    private PrintWriter writer;
    private String username;

    public ChatUI(String username) {
        this.username = username;
    }

    public void show(Stage stage) {

        TextArea chatArea = new TextArea();
        chatArea.setEditable(false);

        TextField input = new TextField();
        input.setPromptText("Type message");

        Button send = new Button("Send");
        Button chooseFile = new Button("Choose File");

        try {

            Socket socket = new Socket("127.0.0.1", 5000);

            writer = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            
            writer.println(username);

            new Thread(() -> {

                try {

                    String message;

                    while ((message = reader.readLine()) != null) {

                        String msg = message;

                        Platform.runLater(() ->
                                chatArea.appendText(msg + "\n")
                        );
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }

            }).start();

        } catch (Exception e) {
            chatArea.appendText("Server not connected\n");
        }

        
        send.setOnAction(e -> {

            String message = input.getText();

            if (!message.isEmpty()) {

                writer.println(message);

                input.clear();
            }
        });

        
        chooseFile.setOnAction(e -> {

            FileChooser fileChooser = new FileChooser();

            File file = fileChooser.showOpenDialog(stage);

            if (file != null) {

                writer.println("/file " + file.getName());

                chatArea.appendText(
                        "You sent file: " +
                                file.getName() +
                                "\n"
                );
            }
        });

        VBox root = new VBox(
                10,
                chatArea,
                input,
                send,
                chooseFile
        );

        Scene scene = new Scene(root, 500, 500);

        stage.setTitle("Chat Room - " + username);

        stage.setScene(scene);

        stage.show();
    }
}