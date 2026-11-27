
package ma.ensa.dao;

import ma.ensa.database.DatabaseConnection;

import java.sql.*;

public class AuthentificationDAO {

    public boolean authentifier(String email, String motDePasse) {

        String sql = "SELECT * FROM Utilisateur WHERE email = ? AND motDePasse = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, motDePasse);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
