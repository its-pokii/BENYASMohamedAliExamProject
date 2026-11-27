
package ma.ensa.util;

import ma.ensa.database.DatabaseConnection;

import java.io.*;
import java.sql.*;

public class ReservationExport {

    public static void exporterCSV() {

        String sql = "SELECT * FROM Reservation";

        try (
                Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql);
                PrintWriter writer = new PrintWriter(
                        new FileWriter("reservations.csv")
                )
        ) {

            writer.println(
                    "ID,Utilisateur,Salle,Date,HeureDebut,HeureFin,Motif,Statut"
            );

            while (rs.next()) {

                writer.println(
                        rs.getInt("id") + "," +
                                rs.getInt("idUtilisateur") + "," +
                                rs.getInt("idSalle") + "," +
                                rs.getDate("date") + "," +
                                rs.getTime("heureDebut") + "," +
                                rs.getTime("heureFin") + "," +
                                rs.getString("motif") + "," +
                                rs.getString("statut")
                );
            }

            System.out.println("Export CSV reussi !");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        exporterCSV();
    }
}
