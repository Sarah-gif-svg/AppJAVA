import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

public class ProduitDAO {
    
    // Méthodes principales
    public static boolean ajouterProduit(Produit produit) {
        if (!validerProduit(produit)) return false;

        String sql = "INSERT INTO produits (reference, nom, marque, categorie, prix, stock, date_ajout, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            preparerStatement(pstmt, produit);
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        produit.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            showError("Erreur lors de l'ajout du produit", e);
        }
        return false;
    }

    public static boolean modifierProduit(Produit produit) {
        if (!validerProduit(produit)) return false;

        String sql = "UPDATE produits SET reference=?, nom=?, marque=?, categorie=?, prix=?, stock=?, description=? WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            preparerStatement(pstmt, produit);
            pstmt.setInt(8, produit.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            showError("Erreur lors de la modification du produit", e);
        }
        return false;
    }

    public static boolean supprimerProduit(int id) {
        String sql = "DELETE FROM produits WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            showError("Erreur lors de la suppression du produit", e);
        }
        return false;
    }

    // Méthodes de requête
    public static Produit getProduitById(int id) {
        String sql = "SELECT * FROM produits WHERE id=?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? mapperProduit(rs) : null;
            }
        } catch (SQLException e) {
            showError("Erreur lors de la récupération du produit", e);
        }
        return null;
    }

    public static List<Produit> getAllProduits() {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produits";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                produits.add(mapperProduit(rs));
            }
        } catch (SQLException e) {
            showError("Erreur lors de la récupération des produits", e);
        }
        return produits;
    }

    public static List<Produit> rechercherProduits(String motCle) {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produits WHERE nom LIKE ? OR reference LIKE ? OR categorie LIKE ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String pattern = "%" + motCle + "%";
            for (int i = 1; i <= 3; i++) {
                pstmt.setString(i, pattern);
            }
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    produits.add(mapperProduit(rs));
                }
            }
        } catch (SQLException e) {
            showError("Erreur lors de la recherche de produits", e);
        }
        return produits;
    }

    // Méthodes utilitaires
    private static boolean validerProduit(Produit produit) {
        if (produit.getNom() == null || produit.getNom().trim().isEmpty() ||
            produit.getReference() == null || produit.getReference().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "Le nom et la référence sont obligatoires", 
                "Erreur de validation", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private static void preparerStatement(PreparedStatement pstmt, Produit produit) throws SQLException {
        pstmt.setString(1, produit.getReference());
        pstmt.setString(2, produit.getNom());
        pstmt.setString(3, produit.getMarque());
        pstmt.setString(4, produit.getCategorie());
        pstmt.setDouble(5, produit.getPrix());
        pstmt.setInt(6, produit.getStock());
        pstmt.setDate(7, new java.sql.Date(produit.getDateAjout().getTime()));
        pstmt.setString(8, produit.getDescription());
    }

    private static Produit mapperProduit(ResultSet rs) throws SQLException {
        Produit produit = new Produit();
        produit.setId(rs.getInt("id"));
        produit.setReference(rs.getString("reference"));
        produit.setNom(rs.getString("nom"));
        produit.setMarque(rs.getString("marque"));
        produit.setCategorie(rs.getString("categorie"));
        produit.setPrix(rs.getDouble("prix"));
        produit.setStock(rs.getInt("stock"));
        produit.setDateAjout(rs.getDate("date_ajout"));
        produit.setDescription(rs.getString("description"));
        return produit;
    }

    private static void showError(String message, SQLException e) {
        JOptionPane.showMessageDialog(null, 
            message + ": " + e.getMessage(),
            "Erreur BD", 
            JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }

    // Méthodes statistiques (version optimisée)
    public static Map<String, Object> getStatsProduits() {
        Map<String, Object> stats = new HashMap<>();
        String[] requetes = {
            "SELECT COUNT(*) FROM produits",
            "SELECT SUM(prix * stock) FROM produits",
            "SELECT nom, prix FROM produits ORDER BY prix DESC LIMIT 1",
            "SELECT categorie, COUNT(*) as count FROM produits GROUP BY categorie ORDER BY count DESC LIMIT 1"
        };

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Nombre total de produits
            try (ResultSet rs = stmt.executeQuery(requetes[0])) {
                stats.put("totalProduits", rs.next() ? rs.getInt(1) : 0);
            }
            
            // Valeur totale du stock
            try (ResultSet rs = stmt.executeQuery(requetes[1])) {
                stats.put("valeurStock", rs.next() ? rs.getDouble(1) : 0.0);
            }
            
            // Produit le plus cher
            try (ResultSet rs = stmt.executeQuery(requetes[2])) {
                if (rs.next()) {
                    stats.put("produitPlusCher", rs.getString("nom") + " (" + rs.getDouble("prix") + "€)");
                }
            }
            
            // Catégorie la plus représentée
            try (ResultSet rs = stmt.executeQuery(requetes[3])) {
                if (rs.next()) {
                    stats.put("categoriePopulaire", rs.getString("categorie"));
                }
            }
            
        } catch (SQLException e) {
            showError("Erreur lors du calcul des statistiques", e);
        }
        return stats;
    }
}