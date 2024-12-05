package fr.tse.fise2.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.MediaTracker;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class HomePage extends JPanel {

    private JPanel contentPanel;

    public HomePage() {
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
        try {
            welcomeLabel.setFont(Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/fonts/AfacadFlux-ExtraBold.ttf"))
                        .deriveFont(72f));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            welcomeLabel.setFont(new Font("Arial", Font.BOLD, 36)); // Fallback font
        }
        welcomeLabel.setBorder(new EmptyBorder(0, 0, 0, 10)); // Add padding to the right of the label
        upperPart.add(welcomeLabel);

        // Add glue to push the login components to the right
        upperPart.add(Box.createHorizontalGlue());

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
                LoginFrame loginFrame = new LoginFrame();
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
        JPanel navigationPanel = new JPanel(new GridBagLayout());
        navigationPanel.setBackground(Color.DARK_GRAY); // Set background color
        navigationPanel.setPreferredSize(new Dimension(200, 600)); // Set preferred size

        // Create tab buttons
        JButton tab1Button = createTabButton("À la une");
        JButton tab2Button = createTabButton("Pour vous");
        JButton tab3Button = createTabButton("Ma bibliothèque");
        JButton tab4Button = createTabButton("Favoris");
        JButton tab5Button = createTabButton("Liste d'achat");

        // Add buttons to the navigation panel with GridBagLayout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0); // Add vertical spacing between buttons
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        gbc.gridy = 0;
        navigationPanel.add(tab1Button, gbc);
        gbc.gridy = 1;
        navigationPanel.add(tab2Button, gbc);
        gbc.gridy = 2;
        navigationPanel.add(tab3Button, gbc);
        gbc.gridy = 3;
        navigationPanel.add(tab4Button, gbc);
        gbc.gridy = 4;
        navigationPanel.add(tab5Button, gbc);

        add(navigationPanel, BorderLayout.WEST);

        // Content area for the current tab
        this.contentPanel = new JPanel();
        contentPanel.setLayout(new CardLayout());
        contentPanel.setBackground(Color.WHITE); // Set background color
        GeneralRecommandation recommandation=new GeneralRecommandation();//ajout du panel lié à la une 
        contentPanel.add(recommandation, "À la une");
        contentPanel.add(new JLabel("Content for Pour vous"), "Pour vous");
        contentPanel.add(new JLabel("Content for Ma bibliothèque"), "Ma bibliothèque");
        contentPanel.add(new JLabel("Content for Favoris"), "Favoris");
        contentPanel.add(new JLabel("Content for Liste d'achat"), "Liste d'achat");
        add(contentPanel, BorderLayout.CENTER);

        // Add action listeners to the buttons to switch content
        CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
        tab1Button.addActionListener(e -> cardLayout.show(contentPanel, "À la une"));
        tab2Button.addActionListener(e -> cardLayout.show(contentPanel, "Pour vous"));
        tab3Button.addActionListener(e -> cardLayout.show(contentPanel, "Ma bibliothèque"));
        tab4Button.addActionListener(e -> cardLayout.show(contentPanel, "Favoris"));
        tab5Button.addActionListener(e -> cardLayout.show(contentPanel, "Liste d'achat"));
    }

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
}