
package ma.ensa.client;

import ma.ensa.model.Request;
import ma.ensa.model.Response;

import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", 5000);

             ObjectOutputStream out =
                     new ObjectOutputStream(socket.getOutputStream());

             ObjectInputStream in =
                     new ObjectInputStream(socket.getInputStream())
        ) {

            String[] reservationData = {
                    "2",
                    "1",
                    "2026-12-01",
                    "08:00:00",
                    "10:00:00",
                    "Reservation Java"
            };

            Request request = new Request(
                    "RESERVER",
                    reservationData
            );

            out.writeObject(request);
            out.flush();

            Response response = (Response) in.readObject();

            System.out.println("Success : " + response.isSuccess());
            System.out.println("Message : " + response.getMessage());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
