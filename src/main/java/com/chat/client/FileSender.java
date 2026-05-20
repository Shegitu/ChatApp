package com.chat.client;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.Socket;

public class FileSender {

    public static void send(
            String path,
            Socket socket
    ) {

        try {

            File file =
                    new File(path);

            FileInputStream fis =
                    new FileInputStream(file);

            DataOutputStream out =
                    new DataOutputStream(
                            socket.getOutputStream()
                    );

            out.writeUTF(
                    file.getName()
            );

            out.writeLong(
                    file.length()
            );

            byte[] buffer =
                    new byte[4096];

            int bytes;

            while ((bytes =
                    fis.read(buffer))
                    != -1) {

                out.write(
                        buffer,
                        0,
                        bytes
                );
            }

            out.flush();

            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}