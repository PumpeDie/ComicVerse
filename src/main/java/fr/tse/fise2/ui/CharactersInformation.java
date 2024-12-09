package fr.tse.fise2.ui;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import fr.tse.fise2.model.CharacterInfo;
/** This class is used to display the information of a comic book chosen by the user.
 * The JLabel displays the title of the comic book and the JTextArea displays the information of the comic book.
 * The information displayed are the title, the authors, the publication date, the genre, the associated image, a mark and a synopsis.
 */


public class CharactersInformation extends JPanel {
    
    // Constructor to display the information of a character

    public CharactersInformation(CharacterInfo character) {

        // Mise en place du panel principal avec BorderLayout
        setLayout(new BorderLayout());


        // panel droite pour les informations du personnage
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.BLACK); 

        // ajout des informations du personnage, à modifier pour les rendre dynamiques
        JLabel nameLabel = new JLabel("Name:" + character.getHeroName());
        nameLabel.setForeground(Color.WHITE); 
        JLabel realNameLabel = new JLabel("Real Name: " + character.getRealName());
        realNameLabel.setForeground(Color.WHITE); 
        JLabel birthLabel = new JLabel("birth: " + character.getBirthDate());
        birthLabel.setForeground(Color.WHITE); 
        JLabel aliasLabel = new JLabel("First appearance: " + character.getAliases());
        aliasLabel.setForeground(Color.WHITE); 
        JLabel countOfIssueAppeareanceLabel = new JLabel("Count of issue appeareance: " + character.getIssueCount());
        countOfIssueAppeareanceLabel.setForeground(Color.WHITE); 
        JTextArea descriptionTextArea = new JTextArea("Description : " + character.getShortDescription());
        descriptionTextArea.setLineWrap(true);
        descriptionTextArea.setWrapStyleWord(true);
        descriptionTextArea.setEditable(false);
        descriptionTextArea.setBackground(Color.BLACK); 
        descriptionTextArea.setForeground(Color.WHITE); 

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
        rightPanel.add(nameLabel, gbc);

        gbc.gridy = 1;
        rightPanel.add(realNameLabel, gbc);

        gbc.gridy = 2;
        rightPanel.add(birthLabel, gbc);

        gbc.gridy = 3;
        rightPanel.add(aliasLabel, gbc);

        gbc.gridy = 4;
        rightPanel.add(countOfIssueAppeareanceLabel, gbc);

        // Ajout d'une description qui prend la moitié inférieure du panneau
        gbc.gridy = 5;
        gbc.weighty = 0.5; // Permet au synopsis de prendre 50% de l'espace vertical
        gbc.fill = GridBagConstraints.BOTH;
        rightPanel.add(new JScrollPane(descriptionTextArea), gbc);

        // Panel gauche pour l'image
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(Color.BLACK); 
        JLabel imageLabel = new JLabel();
        try {
            URL imageUrl = new URL(character.getPhotoUrl());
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
        add(splitPane, BorderLayout.CENTER);
}

public static void main(String[] args) {
    JFrame frame = new JFrame("Character Information");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(1000, 800);

    // Example character info
    CharacterInfo character = new CharacterInfo("Spider-Man", "Peter Parker", "Spidey, Web-Slinger",
            "https://example.com/spiderman.jpg", "1962-08-15",
            "Bitten by a radioactive spider, Peter Parker now has spider-like abilities.", 1000,
            "Marvel Comics", "https://example.com/marvel.jpg");

    CharactersInformation panel = new CharactersInformation(character);
    frame.add(panel);
    frame.setVisible(true);
}
}