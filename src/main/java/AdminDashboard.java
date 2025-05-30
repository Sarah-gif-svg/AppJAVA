import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Map;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

public class AdminDashboard extends JFrame {

    private JPanel sidebar, content;
    private JLabel accueilLabel, produitsLabel, deconnexionLabel;
    private JLabel logoLabel;
    private JTextField searchField;

    // Composants du formulaire
    private JTextField idField, refField, nomField, marqueField, prixField, stockField, dateField;
    private JComboBox<String> categorieCombo;
    private JTextArea descArea;
    private JTable produitsTable;

    // Palette de couleurs
    private final Color DARK_PINK = new Color(188, 108, 132);
    private final Color MEDIUM_BEIGE = new Color(210, 180, 160);
    private final Color LIGHT_BEIGE = new Color(245, 229, 220);
    private final Color SOFT_PINK = new Color(250, 218, 221);
    private final Color LIGHT_PINK = new Color(255, 239, 239);
    private final Color WHITE = Color.WHITE;
    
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
    public AdminDashboard() {
        setTitle("Admin Dashboard - Cosmetique");
        setSize(1300, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));
        
        // Test de connexion à la base de données
       /* try {
            List<Produit> testProduits = ProduitDAO.getAllProduits();
            System.out.println("Connexion à la base réussie. Produits trouvés: " + testProduits.size());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur de connexion à la base de données: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }*/

        initSidebar();
        initContent();
        
        setVisible(true);
    }

    private void initSidebar() {
        sidebar = new JPanel();
        sidebar.setBackground(SOFT_PINK);
        sidebar.setPreferredSize(new Dimension(250, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        
        // Logo panel
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(SOFT_PINK);
        logoPanel.setMaximumSize(new Dimension(250, 150));
        logoPanel.setLayout(new BorderLayout());
        
         JButton backButton = new JButton("←");
    backButton.setFont(new Font("Serif", Font.BOLD, 24));
    backButton.setBorderPainted(false);
    backButton.setContentAreaFilled(false);
    backButton.setForeground(DARK_PINK);
    backButton.addActionListener(e -> {
        // Code pour retourner à la page de login
        this.dispose(); // Ferme la fenêtre actuelle
        new loginPage().setVisible(true); // Ouvre la page de login (à adapter selon votre classe Login)
    });
    logoPanel.add(backButton, BorderLayout.WEST);
    
        
        logoLabel = new JLabel("COSMETIQUE", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Serif", Font.BOLD, 26));
        logoLabel.setForeground(DARK_PINK);
        
        JLabel subTitleLabel = new JLabel("Beauty Products", SwingConstants.CENTER);
        subTitleLabel.setFont(new Font("Serif", Font.ITALIC, 14));
        subTitleLabel.setForeground(DARK_PINK);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(SOFT_PINK);
        titlePanel.add(logoLabel);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        titlePanel.add(subTitleLabel);
        
        logoPanel.add(titlePanel, BorderLayout.CENTER);
        
        JSeparator separator = new JSeparator();
        separator.setBackground(DARK_PINK);
        separator.setMaximumSize(new Dimension(200, 2));
        
        
        
        // Menu labels
        accueilLabel = createMenuLabel("Accueil", "🏠");
        produitsLabel = createMenuLabel("Gestion des Produits", "📦");
        deconnexionLabel = createMenuLabel("Déconnexion", "🚪");

        // Event listeners
        accueilLabel.addMouseListener(new MenuListener());
        produitsLabel.addMouseListener(new MenuListener());
        deconnexionLabel.addMouseListener(new MenuListener());
        
        // Structure sidebar
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(logoPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));
        sidebar.add(separator);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));
        sidebar.add(accueilLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(produitsLabel);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(deconnexionLabel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));

        add(sidebar, BorderLayout.WEST);
    }

    private JLabel createMenuLabel(String text, String icon) {
        JLabel label = new JLabel(icon + "  " + text);
        label.setFont(new Font("Serif", Font.PLAIN, 18));
        label.setForeground(DARK_PINK);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        label.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
        label.setMaximumSize(new Dimension(250, 50));
        
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                label.setOpaque(true);
                label.setBackground(WHITE);
                label.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 5, 0, 0, DARK_PINK),
                    BorderFactory.createEmptyBorder(12, 20, 12, 25)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                label.setOpaque(false);
                label.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
            }
        });
        
        return label;
    }

    private void initContent() {
        content = new JPanel();
        content.setBackground(LIGHT_BEIGE);
        content.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        add(content, BorderLayout.CENTER);
        showDashboard();
    }

  private void showDashboard() {
    content.removeAll();
    content.setLayout(new BorderLayout(20, 20));
    
    // Header
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBackground(WHITE);
    JLabel titleLabel = new JLabel("Tableau de Bord");
    titleLabel.setFont(new Font("Serif", Font.BOLD, 28));
    titleLabel.setForeground(DARK_PINK);
    headerPanel.add(titleLabel, BorderLayout.WEST);
    
    // Bouton de sélection de graphique
   /* JButton switchChartButton = new JButton("Changer de graphique");
    switchChartButton.addActionListener(e -> toggleChartType());
    headerPanel.add(switchChartButton, BorderLayout.EAST);*/

    // Main content panel (cards + chart)
    JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
    mainPanel.setBackground(LIGHT_BEIGE);
    
    // Cards panel
    JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 30, 30));
    cardsPanel.setBackground(LIGHT_BEIGE);
    
    // Récupérer les statistiques
    Map<String, Object> stats = ProduitDAO.getStatsProduits();
    
    JPanel totalProductsPanel = createCard("Nombre de Produits", 
        String.valueOf(stats.getOrDefault("totalProduits", 0)), "📊");
    
    JPanel stockValuePanel = createCard("Valeur du Stock", 
        String.format("%.2f €", stats.getOrDefault("valeurStock", 0.0)), "💰");
    
    JPanel expensiveProductPanel = createCard("Produit Plus Cher", 
        (String) stats.getOrDefault("produitPlusCher", "N/A"), "💎");
    
    JPanel popularCategoryPanel = createCard("Catégorie Populaire", 
        (String) stats.getOrDefault("categoriePopulaire", "N/A"), "🏆");
    
    cardsPanel.add(totalProductsPanel);
    cardsPanel.add(stockValuePanel);
    cardsPanel.add(expensiveProductPanel);
    cardsPanel.add(popularCategoryPanel);
    
    mainPanel.add(cardsPanel, BorderLayout.NORTH);
    
    // Graphique panel (par défaut le camembert)
    JPanel chartPanel = createPieChartPanel(stats);
    mainPanel.add(chartPanel, BorderLayout.CENTER);
    
    content.add(headerPanel, BorderLayout.NORTH);
    content.add(mainPanel, BorderLayout.CENTER);
    
    content.revalidate();
    content.repaint();
}

// Variable pour suivre le type de graphique affiché
private boolean showPieChart = true;

private void toggleChartType() {
    showPieChart = !showPieChart;
    showDashboard(); // Recharge le dashboard avec le nouveau type de graphique
}

private JPanel createChartPanel(Map<String, Object> stats) {
    if (showPieChart) {
        return createPieChartPanel(stats);
    } else {
        return createBarChartPanel(stats);
    }
}

private JPanel createPieChartPanel(Map<String, Object> stats) {
    DefaultPieDataset dataset = new DefaultPieDataset();
    
    // Exemple avec des données statiques (à remplacer par vos vraies données)
    dataset.setValue("soin de corps", 25);
    dataset.setValue("Parfums", 10);
    dataset.setValue("soin de visage", 15);
    dataset.setValue("Maquillage", 45);
    dataset.setValue("Accessoires", 5);
    
    
    // Vous pouvez utiliser vos vraies données comme ceci si disponibles :
    // dataset.setValue((String)stats.get("categorie1Name"), (Number)stats.get("categorie1Value"));
    
    JFreeChart chart = ChartFactory.createPieChart(
        "Répartition par Catégorie",
        dataset,
        true, // légende
        true, // tooltips
        false
    );
    
    // Personnalisation
    chart.setBackgroundPaint(LIGHT_BEIGE);
    PiePlot plot = (PiePlot) chart.getPlot();
    plot.setBackgroundPaint(WHITE);
    plot.setSectionPaint("Maquillage", DARK_PINK);
    plot.setSectionPaint("Parfums", new Color(100, 149, 237));
    plot.setSectionPaint("soin de visage", Color.BLUE);
    plot.setSectionPaint("soin de corps", Color.PINK);
    plot.setSectionPaint("Accessoires", Color.red);
    
    
    
    ChartPanel chartPanel = new ChartPanel(chart);
    chartPanel.setPreferredSize(new Dimension(400, 300));
    
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(LIGHT_BEIGE);
    panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    panel.add(chartPanel, BorderLayout.CENTER);
    return panel;
}

private JPanel createBarChartPanel(Map<String, Object> stats) {
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    
    // Ajout des données (adaptez selon vos besoins)
    dataset.addValue((Number) stats.getOrDefault("totalProduits", 0), "Produits", "Quantité");
    dataset.addValue((Number) stats.getOrDefault("valeurStock", 0), "Stock", "Valeur (€)");
    
    JFreeChart chart = ChartFactory.createBarChart(
        "Statistiques des Produits",
        "Catégories",
        "Valeurs",
        dataset,
        PlotOrientation.VERTICAL,
        true,
        true,
        false
    );
    
    // Personnalisation
    chart.setBackgroundPaint(LIGHT_BEIGE);
    CategoryPlot plot = chart.getCategoryPlot();
    plot.setBackgroundPaint(WHITE);
    plot.setRangeGridlinePaint(DARK_PINK);
    
    BarRenderer renderer = (BarRenderer) plot.getRenderer();
    renderer.setSeriesPaint(0, DARK_PINK);
    renderer.setSeriesPaint(1, new Color(100, 149, 237));
    
    ChartPanel chartPanel = new ChartPanel(chart);
    chartPanel.setPreferredSize(new Dimension(400, 300));
    
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBackground(LIGHT_BEIGE);
    panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    panel.add(chartPanel, BorderLayout.CENTER);
    return panel;
}

private JPanel createCard(String title, String value, String icon) {
    JPanel card = new JPanel(new BorderLayout(10, 10));
    card.setBackground(LIGHT_PINK);
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(DARK_PINK, 1),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));
    
    JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
    titlePanel.setBackground(LIGHT_PINK);
    JLabel iconLabel = new JLabel(icon);
    iconLabel.setFont(new Font("Serif", Font.PLAIN, 22));
    JLabel titleLabel = new JLabel(title);
    titleLabel.setFont(new Font("Serif", Font.BOLD, 18));
    titleLabel.setForeground(DARK_PINK);
    titlePanel.add(iconLabel);
    titlePanel.add(titleLabel);
    
    JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
    valueLabel.setFont(new Font("Serif", Font.BOLD, 32));
    valueLabel.setForeground(DARK_PINK);
    
    card.add(titlePanel, BorderLayout.NORTH);
    card.add(valueLabel, BorderLayout.CENTER);
    
    return card;
}

    private void showProductManagement() {
        content.removeAll();
        content.setLayout(new BorderLayout(20, 20));
        
        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(LIGHT_BEIGE);
        
        JLabel titleLabel = new JLabel("Gestion des Produits");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 28));
        titleLabel.setForeground(DARK_PINK);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        // Search panel
        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.setBackground(LIGHT_BEIGE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        
        searchField = new JTextField(20);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DARK_PINK, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        searchField.setFont(new Font("Serif", Font.PLAIN, 15));
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher un produit...");
        
        JButton searchButton = new JButton("🔍");
        searchButton.setFont(new Font("Serif", Font.PLAIN, 14));
        searchButton.setBackground(DARK_PINK);
        searchButton.setForeground(WHITE);
        searchButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        searchButton.addActionListener(e -> rechercherProduits());
        
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
        
        // Add product button
        JButton addButton = new JButton("Ajouter un Produit");
        addButton.setBackground(DARK_PINK);
        addButton.setForeground(WHITE);
        addButton.setFont(new Font("Serif", Font.BOLD, 14));
        addButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        addButton.addActionListener(e -> clearForm());
        
        JPanel rightPanel = new JPanel(new BorderLayout(10, 0));
        rightPanel.add(searchPanel, BorderLayout.CENTER);
        rightPanel.add(addButton, BorderLayout.EAST);
        headerPanel.add(rightPanel, BorderLayout.CENTER);
        
        // Create form and table
        JPanel formPanel = createProductForm();
        JPanel tablePanel = createProductTable();
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, formPanel, tablePanel);
        splitPane.setDividerLocation(300);
        splitPane.setDividerSize(5);
        
        content.add(headerPanel, BorderLayout.NORTH);
        content.add(splitPane, BorderLayout.CENTER);
        
        content.revalidate();
        content.repaint();
    }

    private JPanel createProductForm() {
        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBackground(LIGHT_PINK);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DARK_PINK, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Form title
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(LIGHT_PINK);
        
        JLabel formTitle = new JLabel("Informations du Produit");
        formTitle.setFont(new Font("Serif", Font.BOLD, 20));
        formTitle.setForeground(DARK_PINK);
        titlePanel.add(formTitle, BorderLayout.WEST);
        
        // Form fields
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setBackground(LIGHT_PINK);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        idField = new JTextField();
        idField.setVisible(false);
        
        // Référence
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Référence:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        refField = new JTextField(20);
        refField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DARK_PINK, 1),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        fieldsPanel.add(refField, gbc);
        
        // Nom
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Nom:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        nomField = new JTextField(20);
        nomField.setBorder(refField.getBorder());
        fieldsPanel.add(nomField, gbc);
        
        // Marque
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Marque:"), gbc);
        gbc.gridx = 3; gbc.weightx = 0.7;
        marqueField = new JTextField(20);
        marqueField.setBorder(refField.getBorder());
        fieldsPanel.add(marqueField, gbc);
        
        // Catégorie
        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Catégorie:"), gbc);
        gbc.gridx = 3; gbc.weightx = 0.7;
        categorieCombo = new JComboBox<>(new String[]{"Maquillage", "Soins Visage", "Soins Corps", "Parfums", "Accessoires"});
        categorieCombo.setBackground(WHITE);
        categorieCombo.setBorder(refField.getBorder());
        fieldsPanel.add(categorieCombo, gbc);
        
        // Prix
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Prix (€):"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        prixField = new JTextField(20);
        prixField.setBorder(refField.getBorder());
        fieldsPanel.add(prixField, gbc);
        
        // Stock
        gbc.gridx = 2; gbc.gridy = 2; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Stock:"), gbc);
        gbc.gridx = 3; gbc.weightx = 0.7;
        stockField = new JTextField(20);
        stockField.setBorder(refField.getBorder());
        fieldsPanel.add(stockField, gbc);
        
        // Date
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Date:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        dateField = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        dateField.setBorder(refField.getBorder());
        dateField.setEditable(false);
        fieldsPanel.add(dateField, gbc);
        
        // Description
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.3;
        fieldsPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.gridwidth = 3; gbc.weightx = 0.7;
        descArea = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(descArea);
        scrollPane.setBorder(refField.getBorder());
        fieldsPanel.add(scrollPane, gbc);
        
        // Buttons
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonsPanel.setBackground(LIGHT_PINK);
        
        JButton resetButton = new JButton("Réinitialiser");
        resetButton.setBackground(MEDIUM_BEIGE);
        resetButton.setForeground(WHITE);
        resetButton.addActionListener(e -> clearForm());
        
        JButton saveButton = new JButton("Enregistrer");
        saveButton.setBackground(DARK_PINK);
        saveButton.setForeground(WHITE);
        saveButton.addActionListener(e -> sauvegarderProduit());
        
        buttonsPanel.add(resetButton);
        buttonsPanel.add(saveButton);
        
        formPanel.add(titlePanel, BorderLayout.NORTH);
        formPanel.add(fieldsPanel, BorderLayout.CENTER);
        formPanel.add(buttonsPanel, BorderLayout.SOUTH);
        
        return formPanel;
    }

    private JPanel createProductTable() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(LIGHT_BEIGE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel tableTitle = new JLabel("Liste des Produits");
        tableTitle.setFont(new Font("Serif", Font.BOLD, 20));
        tableTitle.setForeground(DARK_PINK);
        
        String[] colonnes = {"ID", "Référence", "Nom", "Marque", "Catégorie", "Prix", "Stock", "Actions"};
        List<Produit> produits = ProduitDAO.getAllProduits();
        Object[][] data = new Object[produits.size()][8];
        
        for (int i = 0; i < produits.size(); i++) {
            Produit p = produits.get(i);
            data[i][0] = p.getId();
            data[i][1] = p.getReference();
            data[i][2] = p.getNom();
            data[i][3] = p.getMarque();
            data[i][4] = p.getCategorie();
            data[i][5] = String.format("%.2f €", p.getPrix());
            data[i][6] = p.getStock();
            data[i][7] = "";
        }
        
        DefaultTableModel model = new DefaultTableModel(data, colonnes) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7;
            }
        };
        
        produitsTable = new JTable(model);
        produitsTable.setRowHeight(35);
        produitsTable.getColumnModel().getColumn(7).setCellRenderer(new ButtonRenderer());
        produitsTable.getColumnModel().getColumn(7).setCellEditor(new ButtonEditor(new JCheckBox(), produitsTable));
        
        JScrollPane scrollPane = new JScrollPane(produitsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(DARK_PINK, 1));
        
        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }

    private void sauvegarderProduit() {
    try {
        Produit produit = new Produit();
        if (!idField.getText().isEmpty()) {
            produit.setId(Integer.parseInt(idField.getText()));
        }
        
        produit.setReference(refField.getText());
        produit.setNom(nomField.getText());
        produit.setMarque(marqueField.getText());
        produit.setCategorie((String)categorieCombo.getSelectedItem());
        produit.setPrix(Double.parseDouble(prixField.getText()));
        produit.setStock(Integer.parseInt(stockField.getText()));
        produit.setDescription(descArea.getText());
        
        boolean success;
        if (produit.getId() == 0) {
            success = ProduitDAO.ajouterProduit(produit);
        } else {
            success = ProduitDAO.modifierProduit(produit);
        }
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Produit enregistré avec succès!", 
                "Succès", 
                JOptionPane.INFORMATION_MESSAGE);
            showProductManagement();
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, 
            "Veuillez entrer des valeurs numériques valides pour le prix et le stock", 
            "Erreur de format", 
            JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur: " + e.getMessage(), 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
    }
}

    private void clearForm() {
        idField.setText("");
        refField.setText("");
        nomField.setText("");
        marqueField.setText("");
        categorieCombo.setSelectedIndex(0);
        prixField.setText("");
        stockField.setText("");
        dateField.setText(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        descArea.setText("");
    }

    private void rechercherProduits() {
        String searchText = searchField.getText().trim();
        List<Produit> produits;
        
        if (searchText.isEmpty()) {
            produits = ProduitDAO.getAllProduits();
        } else {
            produits = ProduitDAO.rechercherProduits(searchText);
        }
        
        DefaultTableModel model = (DefaultTableModel) produitsTable.getModel();
        model.setRowCount(0);
        
        for (Produit p : produits) {
            model.addRow(new Object[]{
                p.getId(),
                p.getReference(),
                p.getNom(),
                p.getMarque(),
                p.getCategorie(),
                String.format("%.2f €", p.getPrix()),
                p.getStock(),
                ""
            });
        }
    }

    class ButtonRenderer extends JPanel implements TableCellRenderer {
        private JButton editBtn, deleteBtn;
        
        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
            setBackground(LIGHT_BEIGE);
            
            editBtn = new JButton("✏");
            editBtn.setBackground(DARK_PINK);
            editBtn.setForeground(WHITE);
            
            deleteBtn = new JButton("🗑");
            deleteBtn.setBackground(MEDIUM_BEIGE);
            deleteBtn.setForeground(WHITE);
            
            add(editBtn);
            add(deleteBtn);
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private JPanel panel;
        private JButton editBtn, deleteBtn;
        private JTable table;
        private int row;
        
        public ButtonEditor(JCheckBox checkBox, JTable table) {
            super(checkBox);
            this.table = table;
            
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
            panel.setBackground(LIGHT_BEIGE);
            
            editBtn = new JButton("✏");
            editBtn.setBackground(DARK_PINK);
            editBtn.setForeground(WHITE);
            editBtn.addActionListener(e -> {
                fireEditingStopped();
                int id = (int) table.getModel().getValueAt(row, 0);
                chargerProduit(id);
            });
            
            deleteBtn = new JButton("🗑");
            deleteBtn.setBackground(MEDIUM_BEIGE);
            deleteBtn.setForeground(WHITE);
            deleteBtn.addActionListener(e -> {
                fireEditingStopped();
                supprimerProduit(row);
            });
            
            panel.add(editBtn);
            panel.add(deleteBtn);
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            this.row = row;
            return panel;
        }
        
        @Override
        public Object getCellEditorValue() {
            return "";
        }
        
        private void chargerProduit(int row) {
            int id = (int) table.getModel().getValueAt(row, 0);
            Produit p = ProduitDAO.getProduitById(id);
            
            if (p != null) {
                idField.setText(String.valueOf(p.getId()));
                refField.setText(p.getReference());
                nomField.setText(p.getNom());
                marqueField.setText(p.getMarque());
                categorieCombo.setSelectedItem(p.getCategorie());
                prixField.setText(String.valueOf(p.getPrix()));
                stockField.setText(String.valueOf(p.getStock()));
                descArea.setText(p.getDescription());
            }
        }
        
        private void supprimerProduit(int row) {
            int id = (int) table.getModel().getValueAt(row, 0);
            
            int confirm = JOptionPane.showConfirmDialog(
                null, 
                "Voulez-vous vraiment supprimer ce produit?", 
                "Confirmation", 
                JOptionPane.YES_NO_OPTION
            );
            
            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = ProduitDAO.supprimerProduit(id);
                if (success) {
                    JOptionPane.showMessageDialog(null, "Produit supprimé avec succès!");
                    showProductManagement();
                } else {
                    JOptionPane.showMessageDialog(null, "Erreur lors de la suppression", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    class MenuListener extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            if (e.getSource() == accueilLabel) {
                showDashboard();
            } else if (e.getSource() == produitsLabel) {
                showProductManagement();
            } else if (e.getSource() == deconnexionLabel) {
                int confirm = JOptionPane.showConfirmDialog(
                    null, 
                    "Voulez-vous vous déconnecter?", 
                    "Confirmation", 
                    JOptionPane.YES_NO_OPTION
                );
                
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            new AdminDashboard();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 