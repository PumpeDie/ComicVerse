package fr.tse.fise2.ui;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;

/** This class is used to display the information of a comic book chosen by the user.
 * The JLabel displays the title of the comic book and the JTextArea displays the information of the comic book.
 * The information displayed are the title, the authors, the publication date, the genre, the associated image, a mark and a synopsis.
 */

public class ComicsInformation extends JFrame {
    public ComicsInformation() {
        // Mise en place de la fenêtre
        setTitle("Comic Information");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null); // centre la fenetre au milieu de l'ecran

        // Création du panel principal avec BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Création du menu
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Color.BLACK);
        menuBar.setPreferredSize(new Dimension(1000, 50));
        menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.YELLOW)); // Bord bas en jaune

        // Ajout du logo ComicVine
        JLabel logoLabel = new JLabel("ComicVine");
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 20));
        menuBar.add(logoLabel);

        // Ajout d'un espace flexible entre le logo et le bouton
        menuBar.add(Box.createHorizontalGlue());

        // Ajout du bouton Compte
        JButton accountButton = new JButton("Compte");
        accountButton.setBackground(Color.BLACK);
        accountButton.setForeground(Color.WHITE);
        accountButton.setBorderPainted(false);
        accountButton.setFocusPainted(false);
        menuBar.add(accountButton);

        // Ajout de la barre de menu au panel principal
        mainPanel.add(menuBar, BorderLayout.NORTH);

        // panel droite pour les informations des comics
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.BLACK); 

        // ajout des informations des comics    
        JLabel titleLabel = new JLabel("Title: Example Comic");
        titleLabel.setForeground(Color.WHITE); 
        JLabel authorsLabel = new JLabel("Authors: John Doe, Jane Doe");
        authorsLabel.setForeground(Color.WHITE); 
        JLabel publicationDateLabel = new JLabel("Publication Date: 2023-01-01");
        publicationDateLabel.setForeground(Color.WHITE); 
        JLabel genreLabel = new JLabel("Genre: Action");
        genreLabel.setForeground(Color.WHITE); 
        JLabel markLabel = new JLabel("Mark: 4.5/5");
        markLabel.setForeground(Color.WHITE); 
        JTextArea synopsisTextArea = new JTextArea("Synopsis: This is an example synopsis of the comic book.");
        synopsisTextArea.setLineWrap(true);
        synopsisTextArea.setWrapStyleWord(true);
        synopsisTextArea.setEditable(false);
        synopsisTextArea.setBackground(Color.BLACK); 
        synopsisTextArea.setForeground(Color.WHITE); 

        // Utilisation de GridBagLayout pour un espacement équitable
        rightPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Marges entre les composants
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Ajout des composants au panel droit
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weighty = 0.1; // Permet aux labels de prendre 10% de l'espace vertical
        rightPanel.add(titleLabel, gbc);

        gbc.gridy = 1;
        rightPanel.add(authorsLabel, gbc);

        gbc.gridy = 2;
        rightPanel.add(publicationDateLabel, gbc);

        gbc.gridy = 3;
        rightPanel.add(genreLabel, gbc);

        gbc.gridy = 4;
        rightPanel.add(markLabel, gbc);

        // Ajout du synopsis qui prend la moitié inférieure du panneau
        gbc.gridy = 5;
        gbc.weighty = 0.5; // Permet au synopsis de prendre 50% de l'espace vertical
        gbc.fill = GridBagConstraints.BOTH;
        rightPanel.add(new JScrollPane(synopsisTextArea), gbc);

        // Panel gauche pour l'image
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.BLACK); 
        JLabel imageLabel = new JLabel();
        try {
            URL imageUrl = getClass().getResource("/OPBR0358.jpg");
            if (imageUrl != null) {
            Image image = ImageIO.read(imageUrl);
            // Get image dimensions
            int imageWidth = image.getWidth(null);
            int imageHeight = image.getHeight(null);
            
            // Maximum dimensions for the image
            int maxWidth = 500;
            int maxHeight = 600;
            
            // Calculate scaling if image is too large
            if (imageWidth > maxWidth || imageHeight > maxHeight) {
                double scale = Math.min((double)maxWidth/imageWidth, (double)maxHeight/imageHeight);
                int scaledWidth = (int)(imageWidth * scale);
                int scaledHeight = (int)(imageHeight * scale);
                image = image.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
            }
            
            imageLabel.setIcon(new ImageIcon(image));
            } else {
            imageLabel.setText("Image not found in resources");
            }
        } catch (IOException e) {
            e.printStackTrace();
            imageLabel.setText("Image not available");
        }
        leftPanel.add(imageLabel);

        // JSplitPane pour séparer les deux panels
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(500); // Position fixe du diviseur à la largeur max du leftPanel
        splitPane.setResizeWeight(0.5); // 50% pour le panel gauche
        splitPane.setDividerSize(0); // Cache le diviseur

        // Ajout du JSplitPane au panel principal
        mainPanel.add(splitPane, BorderLayout.CENTER);

        // Ajout du panel principal à la fenêtre
        add(mainPanel);
    }
        public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ComicsInformation frame = new ComicsInformation();
            frame.setVisible(true);
        });
    }
}
