import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Welcome extends JFrame {
    private Image backgroundImage;

    public Welcome() {
        // Charger l'image
        backgroundImage = new ImageIcon("C:\\Users\\LENOVO\\Downloads\\Pink Aesthetic.jpg").getImage();

        // Configuration de la fenêtre
        setTitle("Welcome Page");
        setSize(800, 600);
        setLocationRelativeTo(null); // Centre la fenêtre
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panel de fond personnalisé
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());
        backgroundPanel.setOpaque(false);

        // Panel du formulaire avec transparence
        JPanel formPanel = new JPanel();
        formPanel.setBackground(new Color(255, 255, 255, 150)); // Blanc transparent
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        formPanel.setPreferredSize(new Dimension(600, 400));
        formPanel.setOpaque(true);

        // Titre
        JLabel titleLabel = new JLabel("Welcome to your Application");
        titleLabel.setFont(new Font("Brush Script MT", Font.BOLD, 36));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0)); // Petite marge au-dessus et dessous

        // Bouton Login
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Brush Script MT", Font.BOLD, 20));
        loginButton.setBackground(new Color(250, 128, 114)); // Saumon doux
        loginButton.setForeground(Color.BLACK);
        loginButton.setFocusPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setPreferredSize(new Dimension(200, 50));

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new loginPage().setVisible(true);
            }
        });

        // Bouton Sign Up
        JButton signUpButton = new JButton("Sign Up");
        signUpButton.setFont(new Font("Brush Script MT", Font.BOLD, 20));
        signUpButton.setBackground(new Color(245, 245, 220)); // Beige doux
        signUpButton.setForeground(Color.BLACK);
        signUpButton.setFocusPainted(false);
        signUpButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        signUpButton.setPreferredSize(new Dimension(200, 50));

        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new SignUp().setVisible(true);
            }
        });

        // Ajouter les éléments dans le formPanel
        formPanel.add(titleLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(loginButton);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(signUpButton);

        // Ajouter le formPanel au backgroundPanel
        backgroundPanel.add(formPanel);

        // Définir le panel comme contenu
        setContentPane(backgroundPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Welcome().setVisible(true);
        });
    }
}
