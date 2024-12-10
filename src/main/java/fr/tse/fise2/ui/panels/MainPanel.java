package fr.tse.fise2.ui.panels;

import fr.tse.fise2.controller.MainController;
import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.ComicsCharacter;
import fr.tse.fise2.ui.LoginFrame;
import fr.tse.fise2.ui.components.CustomRoundedBorder;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.swing.*;
import javax.swing.border.*;

import com.formdev.flatlaf.FlatLightLaf;

/**
 * Panel principal de l'application
 * 
 * @version 2.0
 */
public class MainPanel extends JPanel implements MainView {
    private static final String WELCOM_LABEL_FONT_PATH = "src/main/resources/fonts/Heroes Legend.ttf";
    private static final String SEARCH_BAR_FONT_PATH = "src/main/resources/fonts/AfacadFlux-ExtraBold.ttf";
    private static final String DEFAULT_FONT_PATH = "src/main/resources/fonts/AfacadFlux-ExtraBold.ttf";
    private static final String LOGIN_ICON_PATH = "src/main/resources/images/login_icon.png";
    private static final String SEARCH_ICON_PATH = "src/main/resources/images/loupe.png";

    private JPanel contentPanel;
    private JTextField searchBar;
    private MainController controller;

    public MainPanel() throws ApiException {
        // Charger le thème FlatLaf
        FlatLightLaf.setup();

        // Initialiser le contrôleur
        this.controller = new MainController(this);

        // Définir le layout du panel principal
        setLayout(new BorderLayout());

        // Zone de contenu pour l'onglet actuel
        this.contentPanel = createContentPanel();
        add(contentPanel, BorderLayout.CENTER);

        // Créer la partie supérieure du panneau principal
        JPanel upperPart = createUpperPart();
        add(upperPart, BorderLayout.NORTH);

        // Onglets de navigation sur la gauche
        JPanel navigationPanel = createNavigationPanel();
        add(navigationPanel, BorderLayout.WEST);
    }

    /**
     * Créer la partie supérieure du panneau principal (barre de recherche, logo, etc.)
     * @return JPanel contenant la partie supérieure
     */
    private JPanel createUpperPart() {
        JPanel upperPart = new JPanel();
        upperPart.setLayout(new BoxLayout(upperPart, BoxLayout.X_AXIS));	// Use BoxLayout for better control
        upperPart.setBackground(Color.LIGHT_GRAY);							// Set background color
        upperPart.setPreferredSize(new Dimension(800, 150));	// Set preferred size
        upperPart.setBorder(new EmptyBorder(10, 10, 10, 10));	// Add padding around the panel

        // Welcome label
        JLabel welcomeLabel = new JLabel("ComicVERSE");
        try {
            welcomeLabel.setFont(Font.createFont(Font.TRUETYPE_FONT, new File(WELCOM_LABEL_FONT_PATH)).deriveFont(64f));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            welcomeLabel.setFont(new Font("Arial", Font.BOLD, 64)); // Fallback font
        }
        welcomeLabel.setBorder(new EmptyBorder(25, 0, 0, 10)); // Add padding to the right of the label
        upperPart.add(welcomeLabel);

        // Add glue to push the search elements (and later the login elements) to the right
        upperPart.add(Box.createHorizontalGlue());

        // Search bar panel
        JPanel searchBarPanel = createSearchBarPanel();
        upperPart.add(searchBarPanel);

        // Login panel
        JPanel loginPanel = createLoginPanel();
        upperPart.add(loginPanel);

        return upperPart;
    }

    /**
     * Créer un panel pour la barre de recherche
     * @return JPanel contenant la barre de recherche et le bouton de recherche
     */
    private JPanel createSearchBarPanel() {
        JPanel searchBarPanel = new JPanel();
        searchBarPanel.setLayout(new BoxLayout(searchBarPanel, BoxLayout.X_AXIS));
        searchBarPanel.setOpaque(false); // Keep the same background as the parent panel
        int cornerRadius = 30; // Adjust the radius as needed
        Border roundedBorder = new CustomRoundedBorder(cornerRadius, Color.BLACK);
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
        try {
            searchBar.setFont(Font.createFont(Font.TRUETYPE_FONT, new File(SEARCH_BAR_FONT_PATH)).deriveFont(18f));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            searchBar.setFont(new Font("Arial", Font.BOLD, 18)); // Fallback font
        }
        searchBar.setOpaque(false);
        searchBar.setBorder(null); // Remove the default border
        searchBar.setForeground(Color.BLACK); // Set text color
        searchBar.setMaximumSize(new Dimension(500, 30)); // Set maximum size to avoid taking up too much space
        searchBar.setPreferredSize(new Dimension(500, 30)); // Set preferred size to avoid taking up too much space
        searchBarPanel.add(searchBar);

        // Search button with icon
        ImageIcon LoupeIcon = new ImageIcon(SEARCH_ICON_PATH);
        JButton searchButton = new JButton(LoupeIcon);
        searchButton.setOpaque(false);
        searchButton.setContentAreaFilled(false);
        searchButton.setBorderPainted(false);
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchBarPanel.add(searchButton);

        // Add action listeners
        searchButton.addActionListener(e -> controller.performSearch(searchBar.getText().trim()));
        searchBar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    controller.performSearch(searchBar.getText().trim());
                }
            }
        });

        return searchBarPanel;
    }

    /**
     * Créer un panel pour le login
     * @return JPanel contenant le logo et le texte de connexion
     */
    private JPanel createLoginPanel() {
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.X_AXIS));
        loginPanel.setOpaque(false); // Rendre transparent pour correspondre au parent

        // Login logo
        ImageIcon loginIcon = new ImageIcon(LOGIN_ICON_PATH); 
        if (loginIcon.getImageLoadStatus() == MediaTracker.COMPLETE) { // Ensure the path is correct
            JLabel loginLogo = new JLabel(loginIcon);
            loginLogo.setBorder(new EmptyBorder(0, 10, 0, 0)); // Add padding to the left of the label
            loginPanel.add(loginLogo);
        }

        // Sign in text
        JLabel signInLabel = new JLabel("Log in");
        try {
            signInLabel.setFont(Font.createFont(Font.TRUETYPE_FONT, new File(DEFAULT_FONT_PATH)).deriveFont(18f));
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
                LoginFrame loginFrame = new LoginFrame(MainPanel.this);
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

        return loginPanel;
    }

    private JPanel createNavigationPanel() {
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));
        navigationPanel.setBackground(Color.DARK_GRAY);
        navigationPanel.setPreferredSize(new Dimension(200, 600));

        // Create tab buttons
        JButton tab1Button = createTabButton("À la une", Color.RED);
        JButton tab2Button = createTabButton("Pour vous", Color.ORANGE);
        JButton tab3Button = createTabButton("Ma bibliothèque", Color.YELLOW);
        JButton tab4Button = createTabButton("Favoris", Color.PINK);

        navigationPanel.add(tab1Button);
        navigationPanel.add(tab2Button);
        navigationPanel.add(tab3Button);
        navigationPanel.add(tab4Button);

        // Add action listeners to the buttons to switch content
        CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
        tab1Button.addActionListener(e -> {
            cardLayout.show(contentPanel, "À la une");
            ((GeneralRecommandationPanel) contentPanel.getComponent(0)).refreshPanel();
        });
        tab2Button.addActionListener(e -> cardLayout.show(contentPanel, "Pour vous"));
        tab3Button.addActionListener(e -> cardLayout.show(contentPanel, "Ma bibliothèque"));
        tab4Button.addActionListener(e -> {
            cardLayout.show(contentPanel, "Favoris");
            ((FavoritePanel) contentPanel.getComponent(3)).loadFavorites();
        });

        return navigationPanel;
    }

    /**
     * Créer le panel de contenu principal
     * @return 
     */
    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new CardLayout());
        contentPanel.setBackground(Color.WHITE);

        GeneralRecommandationPanel recommandation = new GeneralRecommandationPanel();
        contentPanel.add(recommandation, "À la une");
        contentPanel.add(new JLabel("Content for Pour vous"), "Pour vous");
        contentPanel.add(new JLabel("Content for Ma bibliothèque"), "Ma bibliothèque");
        FavoritePanel favoritePanel = new FavoritePanel();
        contentPanel.add(favoritePanel, "Favoris");
        contentPanel.add(new JLabel("Content for Liste d'achat"), "Liste d'achat");
        contentPanel.add(new JLabel("Content for Résultat de la recherche"), "Résultat de la recherche");

        return contentPanel;
    }

    /**
     * Créer un bouton d'onglet pour la navigation latérale
     * @param text Texte du bouton
     * @param color Couleur de fond du bouton
     * @return JButton pour l'onglet
     */
    private JButton createTabButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE)); // Make the button fit the column width
        button.setBackground(color);
        button.setFocusPainted(false); // Remove the focus border
        try {
            Font font = Font.createFont(Font.TRUETYPE_FONT, new File(DEFAULT_FONT_PATH)).deriveFont(18f);
            button.setFont(font);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            button.setFont(new Font("Arial", Font.BOLD, 18)); // Fallback font
        }

        return button;
    }

    // Method to update the content panel in the center with a new panel (like CharacterGridPanel)
    @Override
    public void updateContentPanel(JPanel newPanel) {
        contentPanel.removeAll(); 	// Remove all existing components
        contentPanel.add(newPanel); // Add the new panel
        contentPanel.revalidate();  // Revalidate the layout
        contentPanel.repaint();     // Redraw the panel
    }

    // Méthode pour effectuer une recherche
    @Override
    public JPanel createSearchResultsPanel(List<ComicsCharacter> characters) {
        JPanel searchResultsPanel = new CharacterGridPanel(characters);
        return searchResultsPanel;
    }

    // Méthode pour afficher des messages d'erreur
    @Override
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    // Méthode pour rafraîchir le contenu après la connexion
    @Override
    public void refreshAfterLogin() {
        SwingUtilities.invokeLater(() -> {
            // Rafraîchir directement le panel actuel
            CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
            
            // Forcer le rafraîchissement de "À la une"
            for (Component comp : contentPanel.getComponents()) {
                if (comp instanceof GeneralRecommandationPanel) {
                    ((GeneralRecommandationPanel) comp).refreshPanel();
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