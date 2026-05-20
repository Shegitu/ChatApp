package com.chat.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private final Connection manager;
    private BufferedReader reader;
    private PrintWriter writer;
    private String username;

    public ClientHandler(Socket socket, Connection manager) throws IOException {

        this.socket = socket;
        this.manager = manager;

        reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );

        writer = new PrintWriter(socket.getOutputStream(), true);
    }

    @Override
    public void run() {

        try {

            username = reader.readLine();

            manager.broadcast("🔵 " + username + " joined the chat");

            String message;

            while ((message = reader.readLine()) != null) {

                // 📁 FILE
                if (message.startsWith("/file ")) {

                    String fileName = message.substring(6);

                    manager.broadcast("📁 " + username + " sent file: " + fileName);

                    manager.saveFile(username, fileName);

                } else {

                    // 💬 MESSAGE
                    manager.broadcast(username + ": " + message);
                }
            }

        } catch (IOException e) {
            System.out.println(username + " disconnected");
        } finally {
            manager.removeClient(this);
            manager.broadcast("🔴 " + username + " left chat");
        }
    }

    public void sendMessage(String message) {
        writer.println(message);
    }
}