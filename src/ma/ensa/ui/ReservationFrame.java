
package ma.ensa.ui;

import ma.ensa.dao.ReservationDAO;

import javax.swing.*;
import java.awt.*;

public class ReservationFrame extends JFrame {

    private JTextField utilisateurField;
    private JTextField salleField;
    private JTextField dateField;
    private JTextField debutField;
    private JTextField finField;
    private JTextField motifField;

    public ReservationFrame() {

        setTitle("Nouvelle Reservation");
        setSize(450, 400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        utilisateurField = new JTextField("2");
        salleField = new JTextField("1");
        dateField = new JTextField("2026-12-01");
        debutField = new JTextField("08:00:00");
        finField = new JTextField("10:00:00");
        motifField = new JTextField();

        JButton reserverButton = new JButton("Reserver");

        panel.add(new JLabel("ID Utilisateur :"));
        panel.add(utilisateurField);

        panel.add(new JLabel("ID Salle :"));
        panel.add(salleField);

        panel.add(new JLabel("Date (YYYY-MM-DD) :"));
        panel.add(dateField);

        panel.add(new JLabel("Heure debut :"));
        panel.add(debutField);

        panel.add(new JLabel("Heure fin :"));
        panel.add(finField);

        panel.add(new JLabel("Motif :"));
        panel.add(motifField);

        panel.add(new JLabel());
        panel.add(reserverButton);

        add(panel);

        reserverButton.addActionListener(e -> reserver());
    }

    private void reserver() {

        try {

            ReservationDAO dao = new ReservationDAO();

            dao.ajouter(
                    Integer.parseInt(utilisateurField.getText()),
                    Integer.parseInt(salleField.getText()),
                    dateField.getText(),
                    debutField.getText(),
                    finField.getText(),
                    motifField.getText()
            );

            JOptionPane.showMessageDialog(
                    this, "Reservation ajoutee avec succes !"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this, "Erreur : " + e.getMessage()
            );
        }
    }
}
