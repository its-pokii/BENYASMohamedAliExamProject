
package ma.ensa.ui;

import ma.ensa.dao.AuthentificationDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Gestion des Reservations - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel emailLabel = new JLabel("Email :");
        emailField = new JTextField();

        JLabel passwordLabel = new JLabel("Mot de passe :");
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Se connecter");

        panel.add(emailLabel);
        panel.add(emailField);

        panel.add(passwordLabel);
        panel.add(passwordField);

        panel.add(new JLabel());
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(e -> connecter());

    }


    private void connecter() {

        String email = emailField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );

        AuthentificationDAO dao = new AuthentificationDAO();

        if (dao.authentifier(email, password)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Connexion reussie !"
            );

            new DashboardFrame().setVisible(true);
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Email ou mot de passe incorrect !"
            );
        }
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
