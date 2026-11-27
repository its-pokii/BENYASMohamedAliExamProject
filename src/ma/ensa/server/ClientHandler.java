
package ma.ensa.server;

import ma.ensa.model.Request;
import ma.ensa.model.Response;
import ma.ensa.dao.ReservationDAO;
import ma.ensa.util.LogService;

import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        String utilisateur = "Inconnu";
        String operation = "UNKNOWN";

        try (
                ObjectOutputStream out =
                        new ObjectOutputStream(socket.getOutputStream());

                ObjectInputStream in =
                        new ObjectInputStream(socket.getInputStream())
        ) {

            Request request = (Request) in.readObject();

            operation = request.getAction();

            Response response;

            if ("RESERVER".equals(operation)) {

                String[] data = (String[]) request.getData();

                utilisateur = data[0];

                try {
                    ReservationDAO dao = new ReservationDAO();

                    synchronized (ReservationDAO.class) {

                        dao.ajouter(
                                Integer.parseInt(data[0]),
                                Integer.parseInt(data[1]),
                                data[2],
                                data[3],
                                data[4],
                                data[5]
                        );
                    }

                    LogService.enregistrer(
                            utilisateur,
                            operation,
                            "SUCCESS"
                    );

                    response = new Response(
                            true,
                            "Reservation ajoutee avec succes !",
                            null
                    );

                } catch (Exception e) {

                    LogService.enregistrer(
                            utilisateur,
                            operation,
                            "ERROR: " + e.getMessage()
                    );

                    response = new Response(
                            false,
                            "Erreur lors de la reservation !",
                            null
                    );
                }

            } else {

                LogService.enregistrer(
                        utilisateur,
                        operation,
                        "ERROR: Action inconnue"
                );

                response = new Response(
                        false,
                        "Action inconnue !",
                        null
                );
            }

            out.writeObject(response);
            out.flush();

        } catch (Exception e) {

            LogService.enregistrer(
                    utilisateur,
                    operation,
                    "ERROR: " + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
