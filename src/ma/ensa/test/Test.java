
package ma.ensa.test;

import ma.ensa.dao.ReservationDAO;
import ma.ensa.database.DatabaseConnection;

import java.sql.Connection;

public class Test {

    public static void main(String[] args) {

        try {
            Connection con =
                    DatabaseConnection.getConnection();

            System.out.println("Connexion reussie !");

            ReservationDAO dao = new ReservationDAO();

            dao.ajouter(
                    2, 1,
                    "2026-12-01",
                    "08:00:00",
                    "10:00:00",
                    "Cours Java"
            );

            dao.afficher();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
