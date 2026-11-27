
package ma.ensa.dao;

import ma.ensa.database.DatabaseConnection;

import java.sql.*;

public class ReservationDAO {

    // CREATE
    public void ajouter(int userId, int salleId,
                        String date, String debut,
                        String fin, String motif)
            throws SQLException {

        String sql = "INSERT INTO Reservation " +
                "(idUtilisateur,idSalle,date,heureDebut," +
                "heureFin,motif,statut) VALUES (?,?,?,?,?,?,?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, salleId);
            ps.setDate(3, java.sql.Date.valueOf(date));
            ps.setTime(4, Time.valueOf(debut));
            ps.setTime(5, Time.valueOf(fin));
            ps.setString(6, motif);
            ps.setString(7, "CONFIRMEE");

            ps.executeUpdate();

            System.out.println("Reservation ajoutee !");
        }
    }

    // READ
    public void afficher() throws SQLException {

        String sql = "SELECT * FROM Reservation";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id")
                );

                System.out.println(
                        "Salle: " + rs.getInt("idSalle")
                );

                System.out.println(
                        "Date: " + rs.getDate("date")
                );

                System.out.println(
                        "Statut: " + rs.getString("statut")
                );

                System.out.println("----------------");
            }
        }
    }

    // UPDATE
    public void modifier(int id, String motif)
            throws SQLException {

        String sql =
                "UPDATE Reservation SET motif=? WHERE id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, motif);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Reservation modifiee !");
        }
    }

    // DELETE (annulation)
    public void supprimer(int id)
            throws SQLException {

        String sql =
                "UPDATE Reservation SET statut='ANNULEE' WHERE id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Reservation annulee !");
        }
    }
}
