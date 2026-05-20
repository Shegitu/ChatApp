package chat.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost", 5000);

            BufferedReader keyboard =
                    new BufferedReader(new InputStreamReader(System.in));

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));

            PrintWriter writer =
                    new PrintWriter(socket.getOutputStream(), true);

            System.out.print("Enter username: ");
            String username = keyboard.readLine();
            writer.println(username);

            new Thread(() -> {
                try {
                    String message;

                    while ((message = reader.readLine()) != null) {
                        System.out.println(message);
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();

            String message;

            while ((message = keyboard.readLine()) != null) {
                writer.println(message);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}