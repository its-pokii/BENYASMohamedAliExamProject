
package ma.ensa.ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Gestion des Reservations");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel(
                "Bienvenue dans Gestion des Reservations",
                SwingConstants.CENTER
        );

        JButton sallesButton = new JButton("Liste des salles");
        JButton reservationButton = new JButton("Nouvelle reservation");
        JButton logoutButton = new JButton("Deconnexion");

        JPanel panel = new JPanel(new GridLayout(4, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        panel.add(title);
        panel.add(sallesButton);
        panel.add(reservationButton);
        panel.add(logoutButton);

        add(panel);

        sallesButton.addActionListener(e -> {
            new SalleFrame().setVisible(true);
        });

        reservationButton.addActionListener(e -> {
            new ReservationFrame().setVisible(true);
        });

        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}
