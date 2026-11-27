
package ma.ensa.ui;

import ma.ensa.database.DatabaseConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SalleFrame extends JFrame {

    private JTextArea textArea;

    public SalleFrame() {

        setTitle("Liste des salles");
        setSize(500, 400);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setEditable(false);

        JButton refreshButton = new JButton("Actualiser");

        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(refreshButton, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> afficherSalles());

        afficherSalles();
    }

    private void afficherSalles() {

        textArea.setText("");

        String sql = "SELECT * FROM Salle";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                textArea.append(
                        "ID : " + rs.getInt("id") + "\n" +
                                "Nom : " + rs.getString("nom") + "\n" +
                                "Type : " + rs.getString("type") + "\n" +
                                "Capacite : " + rs.getInt("capacite") + "\n" +
                                "Disponible : " + rs.getBoolean("disponible") + "\n\n"
                );
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
