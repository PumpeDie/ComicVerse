package fr.tse.fise2.ui;

import javax.swing.*;

import fr.tse.fise2.model.ComicInfo;

import java.awt.*;
import java.net.URL;

public class ComicTile extends JPanel {
    public ComicTile(ComicInfo comic) {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createLineBorder(Color.GRAY, 1)); // Bordure pour chaque vignette

        // Partie centrale : Image du comic
        JButton imageButton = new JButton();
        try {
            if (comic.getImageUrl() != null) {
                ImageIcon comicImage = new ImageIcon(new URL(comic.getImageUrl()));
                Image scaledImage = comicImage.getImage().getScaledInstance(200, 350, Image.SCALE_SMOOTH);
                imageButton.setIcon(new ImageIcon(scaledImage));
            } else {
                throw new Exception("Image manquante");
            }
        } catch (Exception e) {
            imageButton.setBackground(Color.BLACK); // Image noire par défaut
            imageButton.setText("No Image");
        }
        imageButton.setFocusPainted(false); // Désactiver le focus visuel pour un rendu propre
        imageButton.addActionListener(e -> {
            System.out.println("Opening comic details for: " + comic.getName());
        });
        add(imageButton, BorderLayout.CENTER);

        // Partie inférieure : Nom du comic et tag "Comic" dans une grille
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(2, 1)); // 2 lignes : Nom du comic + Tag

        // Ligne 1 : Nom du comic
        JButton nameButton = new JButton(comic.getName());
        nameButton.setHorizontalAlignment(SwingConstants.CENTER); // Centrer le texte
        nameButton.setFocusPainted(false);
        nameButton.addActionListener(e -> {
            System.out.println("Opening comic details for: " + comic.getName());
        });
        bottomPanel.add(nameButton);

        // Ligne 2 : Tag "Comic"
        JPanel tagPanel = new JPanel();
        tagPanel.setLayout(new FlowLayout(FlowLayout.LEFT)); // Disposition de gauche pour l'icône
        tagPanel.setBackground(Color.BLACK); // Couleur de fond pour différencier le tag

        // Charger l'image du tag à partir du classpath
        JLabel tagIcon = new JLabel();
        try {
            // Charger l'icône du tag depuis le classpath
            URL tagImageUrl = getClass().getClassLoader().getResource("images/tagcomic.jpg");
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

        // Ajouter l'icône et le label "Comic" dans le panneau
        JLabel tagLabel = new JLabel("Comic");
        tagLabel.setForeground(Color.white);
        tagPanel.add(tagIcon);
        tagPanel.add(tagLabel);
        bottomPanel.add(tagPanel);

        // Ajouter le panneau inférieur à SOUTH
        add(bottomPanel, BorderLayout.SOUTH);

        // *** Partie des boutons supplémentaires (classes à part à implémenter) ***

        // Ajouter le bouton "Voir les détails"
        // ViewDetailsButton viewDetailsButton = new ViewDetailsButton(comic);
        // bottomPanel.add(viewDetailsButton);

        // Ajouter le bouton "Ajouter à la bibliothèque"
        // AddToLibraryButton addToLibraryButton = new AddToLibraryButton(comic);
        // bottomPanel.add(addToLibraryButton);

        // Ajouter le bouton "Partager"
        // ShareButton shareButton = new ShareButton(comic);
        // bottomPanel.add(shareButton);

        // Vous pouvez remplacer ces commentaires par l'implémentation des classes ViewDetailsButton, AddToLibraryButton, et ShareButton quand vous le souhaitez.
    }
}
