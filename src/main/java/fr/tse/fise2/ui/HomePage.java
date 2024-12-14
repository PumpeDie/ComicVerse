package fr.tse.fise2.ui;

import fr.tse.fise2.ui.components.RoundedBorder;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;

import fr.tse.fise2.ui.components.FavoritePanel;

import javax.swing.*;
import javax.swing.border.*;

import com.formdev.flatlaf.FlatLightLaf;


public class HomePage extends JPanel {

    private JPanel contentPanel;

    private JTextField searchBar;

    public HomePage() {
        // Setup FlatLaf
        FlatLightLaf.setup();

        // Set layout manager
        setLayout(new BorderLayout());

        // Upper part
        JPanel upperPart = new JPanel();
        upperPart.setLayout(new BoxLayout(upperPart, BoxLayout.X_AXIS)); // Use BoxLayout for better control
        upperPart.setBackground(Color.LIGHT_GRAY); // Set background color
        upperPart.setPreferredSize(new Dimension(800, 150)); // Set preferred size
        upperPart.setBorder(new EmptyBorder(10, 10, 10, 10)); // Add padding around the panel

        // Welcome label
        JLabel welcomeLabel = new JLabel("ComicVERSE");
        Font font = null;
        try {
            font = Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/fonts/AfacadFlux-ExtraBold.ttf"));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        welcomeLabel.setFont(font.deriveFont(24f)); // Set font size
        welcomeLabel.setBorder(new EmptyBorder(0, 0, 0, 10)); // Add padding to the right of the label
        upperPart.add(welcomeLabel);

        // Add glue to push the search elements (and later the login elements) to the right
        upperPart.add(Box.createHorizontalGlue());

        // Create a panel to hold the search bar and button
        JPanel searchBarPanel = new JPanel();
        searchBarPanel.setLayout(new BoxLayout(searchBarPanel, BoxLayout.X_AXIS));
        searchBarPanel.setOpaque(false); // Keep the same background as the parent panel
        int cornerRadius = 30; // Adjust the radius as needed
        Border roundedBorder = new RoundedBorder(cornerRadius, Color.BLACK);
        Border paddingBorder = new EmptyBorder(5, 5, 5, 5);
        Border marginBorder = new EmptyBorder(0, 0, 0, 200);
        searchBarPanel.setBorder(BorderFactory.createCompoundBorder(
            marginBorder,
            BorderFactory.createCompoundBorder(
                roundedBorder,
                paddingBorder
            )
        ));
        searchBarPanel.setMaximumSize(new Dimension(500, 70)); // Set maximum size to avoid taking up too much space
        searchBarPanel.setPreferredSize(new Dimension(500, 70)); // Set preferred size to avoid taking up too much space

        searchBar = new JTextField();
        searchBar.setOpaque(false);
        searchBar.setBorder(null); // Remove the default border
        searchBar.setForeground(Color.BLACK); // Set text color
        searchBar.setFont(font.deriveFont(14f)); // Set font size
        searchBar.setMaximumSize(new Dimension(500, 30)); // Set maximum size to avoid taking up too much space
        searchBar.setPreferredSize(new Dimension(500, 30)); // Set preferred size to avoid taking up too much space
        searchBarPanel.add(searchBar);

        // Search button with icon
        ImageIcon LoupeIcon = new ImageIcon("src/main/resources/images/loupe.png");
        JButton searchButton = new JButton(LoupeIcon);
        searchButton.setOpaque(false);
        searchButton.setContentAreaFilled(false);
        searchButton.setBorderPainted(false);
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchBarPanel.add(searchButton);

        // Add action listeners
        searchButton.addActionListener(e -> performSearch());
        searchBar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performSearch();
                }
            }
        });

        upperPart.add(searchBarPanel);

        // Login panel
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.X_AXIS));
        loginPanel.setOpaque(false); // Rendre transparent pour correspondre au parent

        // Login logo
        ImageIcon loginIcon = new ImageIcon("src/main/resources/images/login_icon.png"); 
        if (loginIcon.getImageLoadStatus() == MediaTracker.COMPLETE) { // Ensure the path is correct
            JLabel loginLogo = new JLabel(loginIcon);
            loginLogo.setBorder(new EmptyBorder(0, 10, 0, 0)); // Add padding to the left of the label
            loginPanel.add(loginLogo);
        }

        // Sign in text
        JLabel signInLabel = new JLabel("Se connecter");
        try {
            signInLabel.setFont(Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/fonts/AfacadFlux-ExtraBold.ttf")).deriveFont(18f));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            signInLabel.setFont(new Font("Arial", Font.BOLD, 18)); // Fallback font
        }
        signInLabel.setBorder(new EmptyBorder(0, 10, 0, 0)); // Add padding to the left of the label
        loginPanel.add(signInLabel);

        // Rendre le panel cliquable
        loginPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                LoginFrame loginFrame = new LoginFrame(HomePage.this);
                loginFrame.setVisible(true);
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                signInLabel.setForeground(Color.BLUE);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                signInLabel.setForeground(Color.BLACK);
            }
        });

        // Ajouter le panel de login
        upperPart.add(loginPanel);

        // Ajouter le panel supérieur au panel principal
        add(upperPart, BorderLayout.NORTH);

        // Navigation tabs on the left
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));
        navigationPanel.setBackground(Color.DARK_GRAY); // Set background color
        navigationPanel.setPreferredSize(new Dimension(200,600)); // Set preferred size

        // Create tab buttons
        JButton tab1Button = createTabButton("À la une");
        tab1Button.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        tab1Button.setBackground(Color.red);
        tab1Button.setFocusPainted(false);

        // Allow to stretch both horizontally and vertically
        JButton tab2Button = createTabButton("Pour vous");
        tab2Button.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        tab2Button.setBackground(Color.ORANGE);
        tab2Button.setFocusPainted(false);

        JButton tab3Button = createTabButton("Ma bibliothèque");
        tab3Button.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        tab3Button.setBackground(Color.YELLOW);
        tab3Button.setFocusPainted(false);//enleve le focus quand on clique sur le bouton

        JButton tab4Button = createTabButton("Favoris");
        tab4Button.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE)); 
        tab4Button.setBackground(Color.PINK);
        tab4Button.setFocusPainted(false);
       
        navigationPanel.add(tab1Button);
      
        navigationPanel.add(tab2Button);
        
        navigationPanel.add(tab3Button);
        
        navigationPanel.add(tab4Button);

        add(navigationPanel, BorderLayout.WEST);

        // Content area for the current tab
        this.contentPanel = new JPanel();
        contentPanel.setLayout(new CardLayout());
        contentPanel.setBackground(Color.WHITE); // Set background color
        GeneralRecommandation recommandation=new GeneralRecommandation();//ajout du panel lié à la une 
        contentPanel.add(recommandation, "À la une");
        contentPanel.add(new JLabel("Content for Pour vous"), "Pour vous");
        contentPanel.add(new JLabel("Content for Ma bibliothèque"), "Ma bibliothèque");
        FavoritePanel favoritePanel= new FavoritePanel(); //ajout du panel des favoris
        contentPanel.add(favoritePanel, "Favoris");
        contentPanel.add(new JLabel("Content for Liste d'achat"), "Liste d'achat");
        contentPanel.add(new JLabel ("Content for Résultat de la recherche"), "Résultat de la recherche");
        add(contentPanel, BorderLayout.CENTER);

        // Add action listeners to the buttons to switch content
        CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
        tab1Button.addActionListener(e -> {cardLayout.show(contentPanel, "À la une");
        
        recommandation.refreshPanel(); // Rafraîchir le contenu
        });
        
        tab2Button.addActionListener(e -> cardLayout.show(contentPanel, "Pour vous"));
        tab3Button.addActionListener(e -> cardLayout.show(contentPanel, "Ma bibliothèque"));
        
        tab4Button.addActionListener(e -> {cardLayout.show(contentPanel, "Favoris");
        favoritePanel.loadFavorites(); // Rafraîchir le contenu
        });
        
    }

    // Méthode pour créer un bouton d'onglet
    private JButton createTabButton(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50)); // Make the button fit the column width
        try {
            Font font = Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/fonts/AfacadFlux-ExtraBold.ttf")).deriveFont(18f);
            button.setFont(font);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            button.setFont(new Font("Arial", Font.BOLD, 18)); // Fallback font
        }
        return button;
    }

    // Method to update the content panel in the center with a new panel (like CharacterGridPanel)
    public void updateContentPanel(JPanel newPanel) {
        contentPanel.removeAll(); // Remove all existing components
        contentPanel.add(newPanel); // Add the new panel
        contentPanel.revalidate();  // Revalidate the layout
        contentPanel.repaint();     // Redraw the panel
    }

    // Méthode pour effectuer une recherche
    private void performSearch() {
        String searchQuery = searchBar.getText().trim();
        if (!searchQuery.isEmpty()) {
            // TODO: Implement actual search logic
            System.out.println("Searching for: " + searchQuery);
        }
    }

    // Méthode pour rafrachir le contenu après la connexion
    public void refreshAfterLogin() {
        SwingUtilities.invokeLater(() -> {
            // Rafraîchir directement le panel actuel
            CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
            
            // Forcer le rafraîchissement de "À la une"
            for (Component comp : contentPanel.getComponents()) {
                if (comp instanceof GeneralRecommandation) {
                    ((GeneralRecommandation) comp).refreshPanel();
                }
                if (comp instanceof FavoritePanel) {
                    ((FavoritePanel) comp).loadFavorites();
                }
            }
            
            // Réafficher le panel actuel
            cardLayout.show(contentPanel, "À la une");
        });
    }
}