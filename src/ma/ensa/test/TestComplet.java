
package ma.ensa.test;

import ma.ensa.dao.ReservationDAO;
import ma.ensa.database.DatabaseConnection;
import ma.ensa.util.ReservationExport;
import ma.ensa.util.SerializationTest;

import java.sql.Connection;

public class TestComplet {

    public static void main(String[] args) {

        System.out.println("===== TEST DU PROJET =====");

        // Test 1 : Database
        try {
            Connection con = DatabaseConnection.getConnection();
            System.out.println("[OK] Connexion Database");
            con.close();
        } catch (Exception e) {
            System.out.println("[ERREUR] Database");
            e.printStackTrace();
        }

        // Test 2 : DAO
        try {
            ReservationDAO dao = new ReservationDAO();
            dao.afficher();
            System.out.println("[OK] ReservationDAO");
        } catch (Exception e) {
            System.out.println("[ERREUR] ReservationDAO");
            e.printStackTrace();
        }

        // Test 3 : Export CSV
        try {
            ReservationExport.exporterCSV();
            System.out.println("[OK] Export CSV");
        } catch (Exception e) {
            System.out.println("[ERREUR] Export CSV");
        }

        // Test 4 : Serialization
        try {
            SerializationTest.main(new String[]{});
            System.out.println("[OK] Serialization");
        } catch (Exception e) {
            System.out.println("[ERREUR] Serialization");
            e.printStackTrace();
        }

        System.out.println("===== FIN DES TESTS =====");
    }
}
