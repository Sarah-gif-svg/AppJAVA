import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.util.List;
import java.util.Arrays;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Utilisateure extends JFrame {

    static class Produit {
        String nom;
        String prix;
        String imagePath;

        public Produit(String nom, String prix, String imagePath) {
            this.nom = nom;
            this.prix = prix;
            this.imagePath = imagePath;
        }
    }

    public Utilisateure() {
        setTitle("Galerie de Produits");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel header = new JLabel("Bienvenue dans votre galerie", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(header, BorderLayout.NORTH);

        JPanel galleryPanel = new JPanel(new GridLayout(0, 3, 20, 20));
        galleryPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        galleryPanel.setBackground(Color.WHITE);

        // Liste des produits avec chemin image correct (avec / au début)
        List<Produit> produits = Arrays.asList(
            new Produit("Shampoing", "120 DH", "/Images/shampoing.jpeg")
        );

        for (Produit p : produits) {
            galleryPanel.add(createProductPanel(p.nom, p.prix, p.imagePath));
        }

        JScrollPane scrollPane = new JScrollPane(galleryPanel);
        scrollPane.setBorder(null);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        add(mainPanel);
    }

    private JPanel createProductPanel(String name, String price, String imagePath) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(200, 250));
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        try {
            BufferedImage img = ImageIO.read(getClass().getResource(imagePath));
            if (img != null) {
                Image scaledImg = img.getScaledInstance(180, 120, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaledImg));
            } else {
                imageLabel.setText("Image introuvable");
            }
        } catch (IOException e) {
            imageLabel.setText("Erreur image");
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            imageLabel.setText("Image non trouvée (URL nulle)");
            e.printStackTrace();
        }

        JLabel nameLabel = new JLabel(name, JLabel.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        JLabel priceLabel = new JLabel(price, JLabel.CENTER);
        priceLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        priceLabel.setForeground(new Color(34, 139, 34));

        panel.add(imageLabel, BorderLayout.NORTH);
        panel.add(nameLabel, BorderLayout.CENTER);
        panel.add(priceLabel, BorderLayout.SOUTH);

        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panel.setBackground(new Color(220, 220, 220));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panel.setBackground(new Color(245, 245, 245));
            }
        });

        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Utilisateure().setVisible(true);
        });
    }
}
