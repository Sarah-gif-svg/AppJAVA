import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// import source.BackgroundPanel; // Assure-toi que cette classe existe

public class loginPage extends JFrame {

    // Connexion à la base de données
    private Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/santeconnect", "root", "");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erreur de connexion à la base de données !");
            return null;
        }
    }

    public loginPage() {
        setTitle("Login Page");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Remplace ce backgroundPanel par ta propre classe si besoin
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bg = new ImageIcon("C:\\Users\\LENOVO\\Downloads\\Comment Réduire ses Dépenses en Cosmétiques sans Compromis sur la Qualité.jpg");
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        backgroundPanel.setOpaque(false);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        JButton backButton = new JButton("←");
        backButton.setFont(new Font("Arial", Font.BOLD, 20));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(new Color(250, 128, 114));
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> {
            dispose();
            new Welcome().setVisible(true); // Assure-toi que la classe Welcome existe
        });

        topPanel.add(backButton);

        JPanel formPanel = new JPanel();
        formPanel.setBackground(new Color(255, 255, 255, 150));
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        formPanel.setPreferredSize(new Dimension(400, 350));
        formPanel.setOpaque(true);

        JLabel titleLabel = new JLabel("Login");
        titleLabel.setFont(new Font("Segoe Script", Font.BOLD, 32));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));

        JPasswordField passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setBorder(BorderFactory.createTitledBorder("Mot de passe"));

        String[] roles = {"Utilisateur", "Administrateur"};
        JComboBox<String> roleComboBox = new JComboBox<>(roles);
        roleComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        roleComboBox.setBorder(BorderFactory.createTitledBorder("Se connecter en tant que"));

        JButton loginButton = new JButton("Se connecter");
        loginButton.setBackground(new Color(250, 128, 114));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());
            String role = (String) roleComboBox.getSelectedItem();

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(loginPage.this, "Veuillez remplir tous les champs !");
                return;
            }

            try (Connection conn = connect()) {
                if (conn != null) {
                    String sql;
                    if (role.equals("Administrateur")) {
                        sql = "SELECT * FROM administrateurs WHERE email = ? AND password = ?";
                    } else {
                        // Suppose que la colonne role dans users contient "Utilisateur"
                        sql = "SELECT * FROM users WHERE email = ? AND password = ? AND role = ?";
                    }

                    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                        stmt.setString(1, email);
                        stmt.setString(2, password);
                        if (!role.equals("Administrateur")) {
                            stmt.setString(3, role);
                        }

                        try (ResultSet rs = stmt.executeQuery()) {
                            if (rs.next()) {
                                JOptionPane.showMessageDialog(this, "Connexion réussie en tant que " + role + " !");
                                dispose();

                                if (role.equals("Administrateur")) {
                                    new AdminDashboard().setVisible(true); // Assure-toi que cette classe existe
                                } else {
                                    new Utilisateure().setVisible(true); // Corrige le nom de classe
                                }
                            } else {
                                JOptionPane.showMessageDialog(this, "Email, mot de passe ou rôle incorrect !");
                            }
                        }
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erreur base de données : " + ex.getMessage());
            }
        });

        formPanel.add(titleLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(emailField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(passwordField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(roleComboBox);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(loginButton);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(formPanel);

        backgroundPanel.add(topPanel, BorderLayout.NORTH);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);

        setContentPane(backgroundPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new loginPage().setVisible(true));
    }
}
