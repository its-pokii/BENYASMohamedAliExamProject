
package ma.ensa.util;

import ma.ensa.model.ReservationSerializable;

import java.io.*;

public class SerializationTest {

    public static void main(String[] args) {

        ReservationSerializable reservation =
                new ReservationSerializable(
                        1,
                        2,
                        1,
                        "2026-12-01",
                        "08:00:00",
                        "10:00:00",
                        "Cours Java"
                );

        // Serialization
        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream("reservation.ser")
            );

            out.writeObject(reservation);
            out.close();

            System.out.println("Serialization reussie !");

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Deserialization
        try {
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream("reservation.ser")
            );

            ReservationSerializable r =
                    (ReservationSerializable) in.readObject();

            in.close();

            System.out.println("Deserialization reussie !");
            System.out.println(r);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
