package fr.tse.fise2.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HomePage extends JPanel {

    public HomePage() {
        // Set layout manager
        setLayout(new BorderLayout());

        // Upper part
        JPanel upperPart = new JPanel();
        upperPart.setLayout(new BorderLayout()); // Use BorderLayout for better control
        upperPart.setBackground(Color.LIGHT_GRAY); // Set background color
        upperPart.setPreferredSize(new Dimension(800, 100)); // Set preferred size

        // Welcome label
        JLabel welcomeLabel = new JLabel("ComicVERSE", JLabel.LEFT);
        try {
            welcomeLabel.setFont(Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/fonts/AfacadFlux-ExtraBold.ttf"))
                        .deriveFont(72f));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            welcomeLabel.setFont(new Font("Arial", Font.BOLD, 36)); // Fallback font
        }
        upperPart.add(welcomeLabel, BorderLayout.WEST);

        // Login panel
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        loginPanel.setBackground(Color.LIGHT_GRAY); // Match the background color

        // Login logo
        ImageIcon LoginIcon = new ImageIcon("src/main/resources/images/login_icon.png"); // Ensure the path is correct
        JLabel loginLogo = new JLabel(LoginIcon);

        // Sign in text
        JLabel signInLabel = new JLabel("Se connecter", JLabel.RIGHT);
        try {
            signInLabel.setFont(Font.createFont(Font.TRUETYPE_FONT, new File("src/main/resources/fonts/AfacadFlux-ExtraBold.ttf")).deriveFont(18f));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
            signInLabel.setFont(new Font("Arial", Font.BOLD, 18)); // Fallback font
        }
        loginPanel.add(loginLogo);
        loginPanel.add(signInLabel);
        upperPart.add(loginPanel, BorderLayout.EAST);

        add(upperPart, BorderLayout.NORTH);

        // Navigation tabs on the left
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));
        navigationPanel.setBackground(Color.DARK_GRAY); // Set background color
        navigationPanel.setPreferredSize(new Dimension(200, 600)); // Set preferred size
        JButton tab1Button = new JButton("Tab 1");
        JButton tab2Button = new JButton("Tab 2");
        JButton tab3Button = new JButton("Tab 3");
        navigationPanel.add(tab1Button);
        navigationPanel.add(tab2Button);
        navigationPanel.add(tab3Button);
        add(navigationPanel, BorderLayout.WEST);

        // Content area for the current tab
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new CardLayout());
        contentPanel.setBackground(Color.WHITE); // Set background color
        contentPanel.add(new JLabel("Content for Tab 1"), "Tab 1");
        contentPanel.add(new JLabel("Content for Tab 2"), "Tab 2");
        contentPanel.add(new JLabel("Content for Tab 3"), "Tab 3");
        add(contentPanel, BorderLayout.CENTER);

        // Add action listeners to the buttons to switch content
        CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
        tab1Button.addActionListener(e -> cardLayout.show(contentPanel, "Tab 1"));
        tab2Button.addActionListener(e -> cardLayout.show(contentPanel, "Tab 2"));
        tab3Button.addActionListener(e -> cardLayout.show(contentPanel, "Tab 3"));
    }
}
