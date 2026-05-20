package com.chat.server;

import com.chat.database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class Connection {

    private final List<ClientHandler> clients =
            new ArrayList<>();

    public synchronized void addClient(ClientHandler client) {
        clients.add(client);
    }

    public synchronized void removeClient(ClientHandler client) {
        clients.remove(client);
    }

    
    public synchronized void broadcast(String message) {

        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }

        saveMessage(message);
    }

    
    private void saveMessage(String message) {

    try {

        java.sql.Connection conn =
                DBConnection.getConnection();

        if (conn == null) {
            System.out.println("DB connection failed");
            return;
        }

        System.out.println("Saving message: " + message);

        String sender = "system";
        String text = message;

        if (message.contains(":")) {

            sender = message.split(":")[0];

            text = message.substring(message.indexOf(":") + 1).trim();
        }

        String sql = "INSERT INTO messages(sender, message) VALUES(?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, sender);
        ps.setString(2, text);

        int rows = ps.executeUpdate();

        System.out.println("Inserted rows: " + rows );

    } catch (Exception e) {
        e.printStackTrace();
    }

    public synchronized void saveFile(
        String sender,
        String filename
) {

    try {

        java.sql.Connection conn =DBConnection.getConnection();

        if (conn == null) {
            System.out.println("DB failed");
            return;
        }

        System.out.println(
                "Saving file: " + filename
        );

        String sql =
                "INSERT INTO files(sender, filename) VALUES(?, ?)";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(1, sender);
        ps.setString(2, filename);

        int rows = ps.executeUpdate();

        System.out.println( "Inserted file rows: " + rows );

    } catch (Exception e) {
        e.printStackTrace();
    }
} } 