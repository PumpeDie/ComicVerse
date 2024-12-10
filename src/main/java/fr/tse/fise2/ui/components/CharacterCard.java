package fr.tse.fise2.ui.components;

import javax.swing.*;

import fr.tse.fise2.model.ComicsCharacter;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

/**
 * Classe CharacterCard
 * Cette classe permet de créer des vignettes pour les personnages.
 * Elle peut servir de modèle pour toutes les vignettes à afficher.
 * 
 * @author Lauriane TUTALAMO
 */
public class CharacterCard extends JPanel {
    public CharacterCard(ComicsCharacter character) {

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Color.GRAY, 1)); // Bordure pour chaque vignette

        // Partie centrale : Image
        JButton imageButton = new JButton();
        try {
            if (character.getPhotoUrl() != null) {
                ImageIcon characterImage = new ImageIcon(new URL(character.getPhotoUrl()));
                Image scaledImage = characterImage.getImage().getScaledInstance(200, 350, Image.SCALE_SMOOTH);
                imageButton.setIcon(new ImageIcon(scaledImage));
            } else {
                throw new Exception("Image manquante");
            }
        } catch (Exception e) {
            imageButton.setBackground(Color.BLACK); // Image noire par défaut
            imageButton.setText("No Image");
        }
        imageButton.setFocusPainted(false); // Désactiver le focus visuel pour un rendu propre
        imageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Opening character details for: " + character.getHeroName());
            }
        });
        imageButton.setToolTipText(character.getShortDescription()); 
        add(imageButton, BorderLayout.CENTER);

        // Partie inférieure : Nom et tag dans une grille
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(2, 1)); // 2 lignes : Nom + Tag

        // Ligne 1 : Nom du héros
        JButton nameButton = new JButton(character.getHeroName());
        nameButton.setHorizontalAlignment(SwingConstants.CENTER); // Centrer le texte
        nameButton.setFocusPainted(false);
        //nameButton.setBackground(Color.RED);
        nameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Opening character details for: " + character.getHeroName());
            }
        });
        nameButton.setToolTipText(character.getHeroName()); 
        bottomPanel.add(nameButton);

        // Ligne 2 : Tag "Personnage"
        JPanel tagPanel = new JPanel();
        tagPanel.setLayout(new FlowLayout(FlowLayout.LEFT)); // Disposition de gauche pour l'icône
        tagPanel.setBackground(Color.BLACK); // Couleur de fond pour différencier le tag

        // Charger l'image du tag à partir du classpath
        JLabel tagIcon = new JLabel();
        try {
            // Charger l'icône du tag depuis le classpath
            URL tagImageUrl = getClass().getClassLoader().getResource("images/tagcharacter.jpg");
            if (tagImageUrl != null) {
                ImageIcon tagImage = new ImageIcon(tagImageUrl);
                // Redimensionner l'image du tag
                Image scaledTagImage = tagImage.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH); // Ajustez la taille ici
                tagIcon.setIcon(new ImageIcon(scaledTagImage)); // Affecter l'image redimensionnée
            } else {
                tagIcon.setText("Image manquante"); // Si l'image n'est pas trouvée
            }
        } catch (Exception e) {
            tagIcon.setText("Image manquante"); // Si l'image n'est pas trouvée
        }

        // Ajouter l'icône et le label "Character" dans le panneau
        JLabel tagLabel = new JLabel("Character");
        tagLabel.setForeground(Color.white);
        tagPanel.add(tagIcon);
        tagPanel.add(tagLabel);
        bottomPanel.add(tagPanel);

        // Ajouter le panneau inférieur à SOUTH
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
