
package ma.ensa.server;

import java.io.*;
import java.net.*;

public class Serveur {

    public static void main(String[] args) {

        try (ServerSocket serveur = new ServerSocket(5000)) {

            System.out.println("Serveur demarre...");

            while (true) {

                Socket client = serveur.accept();

                System.out.println("Client connecte !");

                ClientHandler handler = new ClientHandler(client);

                Thread thread = new Thread(handler);

                thread.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
