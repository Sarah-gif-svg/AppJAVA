import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class TestImage extends JFrame {
    public TestImage() {
        setTitle("Test Image");
        setSize(300, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("", JLabel.CENTER);
        add(label);

        try {
            File file = new File("C:\\Users\\LENOVO\\Desktop\\photo\\XXX.jpeg"); // Mets ici ton chemin complet exact
            System.out.println("Chemin absolu : " + file.getAbsolutePath());
            System.out.println("Fichier existe ? " + file.exists());
            
            BufferedImage img = ImageIO.read(file);

            if (img != null) {
                System.out.println("Image chargée : " + img.getWidth() + " x " + img.getHeight());
                Image scaledImg = img.getScaledInstance(250, 200, Image.SCALE_SMOOTH);
                label.setIcon(new ImageIcon(scaledImg));
            } else {
                label.setText("Image introuvable");
            }
        } catch (IOException e) {
            label.setText("Erreur chargement image");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestImage().setVisible(true));
    }
}
