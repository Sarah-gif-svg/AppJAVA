import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import java.awt.Image; 

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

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

    List<Produit> produits;

    public Utilisateure() {
        setTitle("CosmétiqueShop - Galerie de Produits");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(250, 245, 252));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.PINK);
        headerPanel.setBorder(new EmptyBorder(15, 30, 15, 30));

        JLabel titleLabel = new JLabel("CosmétiqueShop");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JButton exportPdfButton = new JButton("Télécharger PDF");
        exportPdfButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        exportPdfButton.setBackground(Color.WHITE);
        exportPdfButton.setForeground(Color.PINK);
        exportPdfButton.addActionListener(e -> exporterEnPDF());
        headerPanel.add(exportPdfButton, BorderLayout.EAST);
        
        // Bouton de retour (flèche)
JButton backButton = new JButton("\u2190"); // Unicode flèche gauche
backButton.setFont(new Font("SansSerif", Font.BOLD, 18));
backButton.setForeground(Color.PINK);
backButton.setBackground(Color.WHITE);
backButton.setFocusPainted(false);
backButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
backButton.addActionListener(e -> {
    // Fermer la fenêtre actuelle
    dispose();
    // Ouvrir la page de login
    new loginPage().setVisible(true); // Remplacez LoginPage par votre classe réelle
});

JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
leftPanel.setOpaque(false);
leftPanel.add(backButton);
leftPanel.add(titleLabel);
headerPanel.add(leftPanel, BorderLayout.WEST);


        // Titre
        JLabel productsTitle = new JLabel("Nos Produits Cosmétiques", JLabel.CENTER);
        productsTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        productsTitle.setForeground(new Color(70, 70, 70));
        productsTitle.setBorder(new EmptyBorder(30, 0, 30, 0));

        // Liste des produits
        produits = Arrays.asList(
            new Produit("Shampoing", "120 DH", "C:\\Users\\LENOVO\\Documents\\photo\\XXX.jpeg"),
            new Produit("Crème visage", "80 DH", "C:\\Users\\LENOVO\\Documents\\photo\\creme.jpeg"),
            new Produit("Parfum", "250 DH", "C:\\Users\\LENOVO\\Documents\\photo\\parfum.jpeg"),
            new Produit("Lotion", "95 DH", "C:\\Users\\LENOVO\\Documents\\photo\\lotion.jpeg"),
            new Produit("Gel douche", "70 DH", "C:\\Users\\LENOVO\\Documents\\photo\\gel_douche.jpeg"),
            new Produit("Savon", "40 DH", "C:\\Users\\LENOVO\\Documents\\photo\\savon.jpeg"),
            new Produit("Huile essentielle", "180 DH", "C:\\Users\\LENOVO\\Documents\\photo\\huile.jpeg"),
            new Produit("Masque", "100 DH", "C:\\Users\\LENOVO\\Documents\\photo\\masque.jpeg"),
            new Produit("Déodorant", "30 DH", "C:\\Users\\LENOVO\\Documents\\photo\\deodorant.jpeg"),
            new Produit("Rouge à lèvres", "110 DH", "C:\\Users\\LENOVO\\Documents\\photo\\rouge_a_levres.jpeg"),
            new Produit("Crème hydratante", "150 DH", "C:\\Users\\LENOVO\\Documents\\photo\\creme_hydratante.jpeg"),
            new Produit("Conceleur", "200 DH", "C:\\Users\\LENOVO\\Documents\\photo\\Conceler.jpeg"),
            new Produit("Palette", "400 DH", "C:\\Users\\LENOVO\\Documents\\photo\\palète.jpeg"),
            new Produit("Mascara", "100 DH", "C:\\Users\\LENOVO\\Documents\\photo\\Mascara.jpeg")
        );

        // Grille des produits
        JPanel productsGrid = new JPanel(new GridLayout(0, 4, 25, 35));
        productsGrid.setBorder(new EmptyBorder(0, 40, 40, 40));
        productsGrid.setBackground(new Color(250, 245, 252));

        for (Produit p : produits) {
            productsGrid.add(createProductCard(p));
        }

        JScrollPane scrollPane = new JScrollPane(productsGrid);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(new Color(250, 245, 252));

        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(new Color(250, 245, 252));
        mainContent.add(productsTitle, BorderLayout.NORTH);
        mainContent.add(scrollPane, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel();
        footer.setBackground(Color.PINK);
        footer.setBorder(new EmptyBorder(15, 0, 15, 0));
        JLabel footerText = new JLabel("© 2025 CosmétiqueShop - Tous droits réservés", JLabel.CENTER);
        footerText.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footerText.setForeground(Color.WHITE);
        footer.add(footerText);

        // Ajout des éléments à la JFrame
        add(headerPanel, BorderLayout.NORTH);
        add(mainContent, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel createProductCard(Produit produit) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(220, 350));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Image produit
        JPanel imagePanel = new JPanel();
        imagePanel.setPreferredSize(new Dimension(190, 190));
        imagePanel.setBackground(new Color(250, 245, 252));
        imagePanel.setBorder(BorderFactory.createLineBorder(new Color(240, 240, 240), 1));

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        // Chargement et redimensionnement de l'image
        File imgFile = new File(produit.imagePath);
        if (imgFile.exists()) {
            ImageIcon icon = new ImageIcon(produit.imagePath);
            Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(img));
        } else {
            imageLabel.setText("Image non trouvée");
            imageLabel.setHorizontalTextPosition(JLabel.CENTER);
            imageLabel.setForeground(Color.GRAY);
        }

        imagePanel.add(imageLabel);

        // Info produit
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(new EmptyBorder(10, 5, 10, 5));

        JLabel nameLabel = new JLabel(produit.nom, JLabel.CENTER);
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        nameLabel.setForeground(new Color(70, 70, 70));

        JLabel priceLabel = new JLabel(produit.prix, JLabel.CENTER);
        priceLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        priceLabel.setForeground(new Color(138, 43, 226));

        JButton buyButton = new JButton("Acheter");
        buyButton.setBackground(Color.PINK);
        buyButton.setForeground(Color.WHITE);
        buyButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Vous avez acheté : " + produit.nom + " pour " + produit.prix,
                "Achat effectué",
                JOptionPane.INFORMATION_MESSAGE);
        });

        infoPanel.add(nameLabel);
        infoPanel.add(priceLabel);
        infoPanel.add(buyButton);

        card.add(imagePanel, BorderLayout.CENTER);
        card.add(infoPanel, BorderLayout.SOUTH);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(138, 43, 226), 2),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
                ));
            }

            public void mouseExited(MouseEvent evt) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
                ));
            }
        });

        return card;
    }

    private void exporterEnPDF() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Enregistrer la galerie au format PDF");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichier PDF", "pdf"));

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            try {
                String chemin = fileChooser.getSelectedFile().getAbsolutePath();
                if (!chemin.toLowerCase().endsWith(".pdf")) {
                    chemin += ".pdf";
                }

                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(chemin));
                document.open();

                Paragraph titre = new Paragraph("Galerie de Produits Cosmétiques\n\n");
                titre.setAlignment(Element.ALIGN_CENTER);
                document.add(titre);

                for (Produit p : produits) {
                    document.add(new Paragraph(p.nom + " - " + p.prix));

                    // Image iText : on utilise le chemin absolu
                    File imgFile = new File(p.imagePath);
                    if (imgFile.exists()) {
                        // Utiliser le nom complet pour éviter le conflit d'import
                        com.itextpdf.text.Image image = com.itextpdf.text.Image.getInstance(p.imagePath);
                        image.scaleToFit(200, 200);
                        image.setAlignment(Element.ALIGN_CENTER);
                        document.add(image);
                    }
                    document.add(new Paragraph("\n"));
                }

                document.close();

                JOptionPane.showMessageDialog(this, "Galerie exportée en PDF avec succès !");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erreur lors de l'exportation en PDF : " + ex.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Utilisateure().setVisible(true);
        });
    }
}
