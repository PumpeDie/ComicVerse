package fr.tse.fise2.SearchCharacter;

import fr.tse.fise2.api.ApiClient;
import fr.tse.fise2.api.CharacterInfoExtractor;
import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.CharacterInfo;
import fr.tse.fise2.ui.CharacterGridPanel;
import fr.tse.fise2.ui.HomePage;

import javax.swing.*;
import java.awt.*;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

public class SubstitutionPanel extends JPanel {
    private JTextField searchField;  // Champ de texte pour la recherche
    private JButton searchButton;    // Bouton pour lancer la recherche
    private HomePage homePage;       // Référence à la page d'accueil

    public SubstitutionPanel(HomePage homePage) {
        this.homePage = homePage;

        // Configurer le layout
        setLayout(new BorderLayout());

        // Champ de recherche et bouton de recherche
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.X_AXIS));
        searchField = new JTextField(20);
        searchButton = new JButton("Rechercher");
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        add(searchPanel, BorderLayout.NORTH);

        // Action du bouton de recherche
        searchButton.addActionListener(e -> onSearchButtonClicked());
    }

    // Méthode appelée lorsque l'utilisateur clique sur le bouton de recherche
    private void onSearchButtonClicked() {
        String characterName = searchField.getText().trim();

        if (!characterName.isEmpty()) {
            try {
                // Formater le nom du personnage pour l'URL (espaces -> %20, etc.)
                String formattedCharacterName = formatCharacterNameForUrl(characterName);

                // Appeler l'API pour récupérer les personnages
                ApiClient apiClient = new ApiClient();
                List<CharacterInfo> characters = CharacterInfoExtractor.getCharacterInfo(apiClient, formattedCharacterName);

                // Créer le panneau de personnages (CharacterGridPanel)
                CharacterGridPanel gridPanel = new CharacterGridPanel(characters);

                // Mettre à jour le panneau central de la HomePage
                homePage.updateContentPanel(gridPanel); // Mettre à jour le contenu dynamique

            } catch (ApiException ex) {
                JOptionPane.showMessageDialog(this,
                        "Erreur lors de la récupération des informations : " + ex.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Veuillez entrer un nom de personnage.", "Erreur", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Méthode pour formater le nom du personnage pour l'URL
    private static String formatCharacterNameForUrl(String characterName) {
        try {
            return URLEncoder.encode(characterName, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return characterName;  // Si l'encodage échoue, retourner le nom tel quel
        }
    }

    // Méthode main pour lancer l'application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Créer la fenêtre principale (HomePage)
            HomePage homePage = new HomePage();

            // Créer le SubstitutionPanel et l'ajouter à la fenêtre principale
            SubstitutionPanel substitutionPanel = new SubstitutionPanel(homePage);
            homePage.updateContentPanel(substitutionPanel); // Placer le SubstitutionPanel dans la page d'accueil

            // Afficher la fenêtre (c'est ici que vous lancez la fenêtre)
            JFrame frame = new JFrame("Comic Search");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(homePage);
            frame.pack();
            frame.setVisible(true);
        });
    }
}

