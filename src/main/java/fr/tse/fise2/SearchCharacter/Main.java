package fr.tse.fise2.SearchCharacter;

import fr.tse.fise2.api.ApiClient;
import fr.tse.fise2.exception.ApiException;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Création de l'instance ApiClient
                ApiClient apiClient = new ApiClient();

                // Nom du personnage à rechercher
                String characterName = "Superman"; // Exemple : "Frankenstein" ou "Spider-Man"

                // Appel à la méthode pour récupérer la liste des personnages
                List<CharacterInfo> characters = CharacterInfoExtractor.getCharacterInfo(apiClient, characterName);

                // Créez une fenêtre principale pour afficher le panneau
                JFrame frame = new JFrame("Character Grid Panel");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(1000, 800);
                frame.setLocationRelativeTo(null);

                // Créez le CharacterGridPanel et ajoutez-le à la fenêtre
                CharacterGridPanel gridPanel = new CharacterGridPanel(characters);
                frame.add(gridPanel, BorderLayout.CENTER);

                // Rendre la fenêtre visible
                frame.setVisible(true);

            } catch (ApiException e) {
                JOptionPane.showMessageDialog(null,
                        "Erreur lors de la récupération des informations : " + e.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
