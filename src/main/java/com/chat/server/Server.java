package com.chat.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket;
    private Connection manager;

    public Server() throws IOException {

        serverSocket = new ServerSocket(5000);
        manager = new Connection();

        System.out.println("Chat Server started on port 5000...");
    }

    public void start() {

        try {

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected: " + socket.getInetAddress());

                ClientHandler client =
                        new ClientHandler(socket, manager);

                manager.addClient(client);

                Thread thread = new Thread(client);
                thread.start();
            }

        } catch (IOException e) {

            System.out.println("Server error: " + e.getMessage());

        } finally {

            stop();
        }
    }

    public void stop() {

        try {

            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        try {

            Server server = new Server();
            server.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}