package fr.tse.fise2.ui;

import fr.tse.fise2.model.CharacterInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CharacterGridPanelTest {

    private CharacterGridPanel gridPanel;
    private List<CharacterInfo> characterList;

    @BeforeEach
    void setUp() {
        // Création de quelques personnages pour les tests
        characterList = Arrays.asList(
                new CharacterInfo("Spider-Man", "Peter Parker", "Spidey", "http://photo-url.com", "12/08/1962", "A friendly neighborhood Spider-Man.", 200, "Marvel Comics", "http://publisher-image.com"),
                new CharacterInfo("Iron Man", "Tony Stark", "Shellhead", "http://ironman-photo-url.com", "29/05/1963", "A wealthy businessman and inventor.", 300, "Marvel Comics", "http://ironman-publisher-image.com"),
                new CharacterInfo("Hulk", "Bruce Banner", "Green Giant", "http://hulk-photo-url.com", "19/11/1962", "The strongest there is.", 150, "Marvel Comics", "http://hulk-publisher-image.com")
        );

        gridPanel = new CharacterGridPanel(characterList);
    }

    // Test de la création de la grille et de l'affichage des personnages
    @Test
void testGridPanelCreation() {
    // Crée une instance de CharacterGridPanel avec des personnages
    List<CharacterInfo> characters = Arrays.asList(
        new CharacterInfo("Spider-Man", "Peter Parker", "Spidey", "http://photo-url.com", "12/08/1962", "A friendly neighborhood Spider-Man.", 200, "Marvel Comics", "http://publisher-image.com"),
        new CharacterInfo("Captain America", "Steve Rogers", "Cap", "http://cap-photo.com", "04/07/1941", "Super soldier with a shield.", 250, "Marvel Comics", "http://cap-publisher.com"),
        new CharacterInfo("Thor", "Thor Odinson", "God of Thunder", "http://thor-photo.com", "01/08/1962", "The Asgardian god of thunder.", 200, "Marvel Comics", "http://thor-publisher.com"),
        new CharacterInfo("Hulk", "Bruce Banner", "Green Giant", "http://hulk-photo.com", "01/12/1962", "The scientist who transforms into a raging green giant.", 100, "Marvel Comics", "http://hulk-publisher.com"),
        new CharacterInfo("Black Widow", "Natasha Romanoff", "Nat", "http://bw-photo.com", "09/11/1984", "A deadly spy and Avenger.", 150, "Marvel Comics", "http://bw-publisher.com"),
        new CharacterInfo("Hawkeye", "Clint Barton", "Clint", "http://hawkeye-photo.com", "07/01/1985", "Master archer and Avenger.", 200, "Marvel Comics", "http://hawkeye-publisher.com"),
        new CharacterInfo("Black Panther", "T'Challa", "King of Wakanda", "http://bp-photo.com", "01/05/1966", "The king of Wakanda and protector of the realm.", 180, "Marvel Comics", "http://bp-publisher.com"),
        new CharacterInfo("Doctor Strange", "Stephen Strange", "Sorcerer Supreme", "http://strange-photo.com", "10/11/1963", "The Sorcerer Supreme, master of the mystic arts.", 120, "Marvel Comics", "http://strange-publisher.com"),
        new CharacterInfo("Ant-Man", "Scott Lang", "Ant-Man", "http://antman-photo.com", "23/07/1989", "The shrinking hero with a big heart.", 140, "Marvel Comics", "http://antman-publisher.com"),
        new CharacterInfo("Wolverine", "Logan", "James Howlett", "http://wolverine-photo.com", "20/06/1886", "The mutant with regenerative healing and claws.", 200, "Marvel Comics", "http://wolverine-publisher.com"),
        new CharacterInfo("Deadpool", "Wade Wilson", "Merc with a Mouth", "http://deadpool-photo.com", "12/02/1991", "The unpredictable anti-hero.", 250, "Marvel Comics", "http://deadpool-publisher.com"),
        new CharacterInfo("Vision", "Victor Shade", "Synthetic Man", "http://vision-photo.com", "20/03/1968", "The android Avenger with human emotions.", 150, "Marvel Comics", "http://vision-publisher.com")
    );

    CharacterGridPanel gridPanel = new CharacterGridPanel(characters);

    // Vérifie que le gridPanel a bien été initialisé
    assertNotNull(gridPanel);

    // Accède au JScrollPane contenant gridPanel
    JScrollPane scrollPane = (JScrollPane) gridPanel.getComponent(0);

    // Récupère le JPanel contenu dans le JScrollPane
    JPanel grid = (JPanel) scrollPane.getViewport().getView();

    // Vérifie que le panneau de la grille (grid) a bien été créé et contient des personnages
    assertTrue(grid.getComponentCount() > 0); // Le gridPanel devrait avoir au moins un personnage
}


    // Test de la pagination
    @Test
void testPagination() {
    // Créer une liste de 30 personnages (plus de 25 pour tester la pagination)
    List<CharacterInfo> characters = Arrays.asList(
        new CharacterInfo("Spider-Man", "Peter Parker", "Spidey", "http://photo-url.com", "12/08/1962", "A friendly neighborhood Spider-Man.", 200, "Marvel Comics", "http://publisher-image.com"),
        new CharacterInfo("Iron Man", "Tony Stark", "Shellhead", "http://ironman-photo.com", "29/05/1963", "Genius billionaire philanthropist.", 150, "Marvel Comics", "http://ironman-publisher.com"),
        new CharacterInfo("Captain America", "Steve Rogers", "Cap", "http://cap-photo.com", "04/07/1941", "Super soldier with a shield.", 250, "Marvel Comics", "http://cap-publisher.com"),
        new CharacterInfo("Thor", "Thor Odinson", "God of Thunder", "http://thor-photo.com", "01/08/1962", "The Asgardian god of thunder.", 200, "Marvel Comics", "http://thor-publisher.com"),
        new CharacterInfo("Hulk", "Bruce Banner", "Green Giant", "http://hulk-photo.com", "01/12/1962", "The scientist who transforms into a raging green giant.", 100, "Marvel Comics", "http://hulk-publisher.com"),
        new CharacterInfo("Black Widow", "Natasha Romanoff", "Nat", "http://bw-photo.com", "09/11/1984", "A deadly spy and Avenger.", 150, "Marvel Comics", "http://bw-publisher.com"),
        new CharacterInfo("Hawkeye", "Clint Barton", "Clint", "http://hawkeye-photo.com", "07/01/1985", "Master archer and Avenger.", 200, "Marvel Comics", "http://hawkeye-publisher.com"),
        new CharacterInfo("Black Panther", "T'Challa", "King of Wakanda", "http://bp-photo.com", "01/05/1966", "The king of Wakanda and protector of the realm.", 180, "Marvel Comics", "http://bp-publisher.com"),
        new CharacterInfo("Doctor Strange", "Stephen Strange", "Sorcerer Supreme", "http://strange-photo.com", "10/11/1963", "The Sorcerer Supreme, master of the mystic arts.", 120, "Marvel Comics", "http://strange-publisher.com"),
        new CharacterInfo("Ant-Man", "Scott Lang", "Ant-Man", "http://antman-photo.com", "23/07/1989", "The shrinking hero with a big heart.", 140, "Marvel Comics", "http://antman-publisher.com"),
        new CharacterInfo("Wolverine", "Logan", "James Howlett", "http://wolverine-photo.com", "20/06/1886", "The mutant with regenerative healing and claws.", 200, "Marvel Comics", "http://wolverine-publisher.com"),
        new CharacterInfo("Deadpool", "Wade Wilson", "Merc with a Mouth", "http://deadpool-photo.com", "12/02/1991", "The unpredictable anti-hero.", 250, "Marvel Comics", "http://deadpool-publisher.com"),
        new CharacterInfo("Vision", "Victor Shade", "Synthetic Man", "http://vision-photo.com", "20/03/1968", "The android Avenger with human emotions.", 150, "Marvel Comics", "http://vision-publisher.com"),
        new CharacterInfo("Scarlet Witch", "Wanda Maximoff", "Wanda", "http://scarletwitch-photo.com", "16/09/1968", "The mutant with reality-bending powers.", 160, "Marvel Comics", "http://scarletwitch-publisher.com"),
        new CharacterInfo("Falcon", "Sam Wilson", "Captain America", "http://falcon-photo.com", "23/10/1982", "The flying Avenger, new Captain America.", 180, "Marvel Comics", "http://falcon-publisher.com"),
        new CharacterInfo("Silver Surfer", "Norrin Radd", "Surfer", "http://silversurfer-photo.com", "05/08/1966", "The cosmic hero with the power cosmic.", 120, "Marvel Comics", "http://silversurfer-publisher.com"),
        new CharacterInfo("Gamora", "Gamora Zen Whoberi Ben Titan", "Most Dangerous Woman in the Universe", "http://gamora-photo.com", "05/06/1969", "The deadliest woman in the universe, member of the Guardians.", 130, "Marvel Comics", "http://gamora-publisher.com"),
        new CharacterInfo("Drax", "Drax the Destroyer", "Drax", "http://drax-photo.com", "02/12/1975", "The destroyer, member of the Guardians.", 140, "Marvel Comics", "http://drax-publisher.com"),
        new CharacterInfo("Rocket", "Rocket Raccoon", "Rocket", "http://rocket-photo.com", "01/08/1977", "The smart-talking raccoon and weapons expert.", 160, "Marvel Comics", "http://rocket-publisher.com"),
        new CharacterInfo("Groot", "Groot", "Groot", "http://groot-photo.com", "23/05/1973", "The tree-like hero with a simple vocabulary.", 170, "Marvel Comics", "http://groot-publisher.com"),
        new CharacterInfo("Star-Lord", "Peter Quill", "Star-Lord", "http://star-lord-photo.com", "24/02/1979", "The leader of the Guardians of the Galaxy.", 190, "Marvel Comics", "http://star-lord-publisher.com"),
        new CharacterInfo("Shang-Chi", "Shang-Chi", "Master of Kung Fu", "http://shang-chi-photo.com", "01/01/1973", "The martial arts master with the ten rings.", 210, "Marvel Comics", "http://shang-chi-publisher.com"),
        new CharacterInfo("Elektra", "Elektra Natchios", "Elektra", "http://elektra-photo.com", "09/03/1980", "The deadly assassin and Daredevil's ally.", 100, "Marvel Comics", "http://elektra-publisher.com"),
        new CharacterInfo("Luke Cage", "Carl Lucas", "Power Man", "http://lukecage-photo.com", "11/09/1972", "The bulletproof hero of Harlem.", 220, "Marvel Comics", "http://lukecage-publisher.com"),
        new CharacterInfo("Iron Fist", "Danny Rand", "Iron Fist", "http://ironfist-photo.com", "01/06/1985", "The martial artist with the power of the Iron Fist.", 110, "Marvel Comics", "http://ironfist-publisher.com"),
        new CharacterInfo("Jessica Jones", "Jessica Campbell Jones", "Alias", "http://jessicajones-photo.com", "07/11/1982", "The private investigator with super strength.", 130, "Marvel Comics", "http://jessicajones-publisher.com"),
        new CharacterInfo("Punisher", "Frank Castle", "Punisher", "http://punisher-photo.com", "04/08/1970", "The vigilante who punishes criminals.", 140, "Marvel Comics", "http://punisher-publisher.com")
    );

    // Créer une instance de CharacterGridPanel
    CharacterGridPanel gridPanel = new CharacterGridPanel(characters);

    // Récupérer les boutons de pagination "Suivant" et "Précédent"
    JPanel navigationPanel = (JPanel) gridPanel.getComponent(1); // Le panneau de navigation se trouve en bas
    JButton prevButton = (JButton) navigationPanel.getComponent(0); // Le bouton "Précédent"
    JButton nextButton = (JButton) navigationPanel.getComponent(2); // Le bouton "Suivant"

    // Vérifier la page initiale (doit être Page 1 / 2)
    JLabel pageLabel = (JLabel) navigationPanel.getComponent(1); // Le label de la page
    assertEquals("Page 1 / 2", pageLabel.getText()); // Au départ, on est sur la page 1

    // Cliquer sur le bouton "Suivant" pour aller à la page suivante
    nextButton.doClick(); // Simuler un clic sur le bouton "Suivant"

    // Vérifier que la page est mise à jour
    assertEquals("Page 2 / 2", pageLabel.getText()); // Vérifier que la page affichée est la 2ème page

    // Cliquer sur le bouton "Précédent" pour revenir à la page précédente
    prevButton.doClick(); // Simuler un clic sur le bouton "Précédent"

    // Vérifier que la page est revenue à la première
    assertEquals("Page 1 / 2", pageLabel.getText()); // Vérifier que la page affichée est à nouveau la 1ère
}


    // Test de la gestion des panneaux vides lorsque la page ne contient pas assez de personnages
    @Test
void testEmptySlotsInGrid() {
    // Créer un CharacterGridPanel avec un nombre de personnages inférieur à la capacité d'une page
    List<CharacterInfo> fewCharacters = Arrays.asList(
            new CharacterInfo("Spider-Man", "Peter Parker", "Spidey", "http://photo-url.com", "12/08/1962", "A friendly neighborhood Spider-Man.", 200, "Marvel Comics", "http://publisher-image.com")
    );
    CharacterGridPanel smallGridPanel = new CharacterGridPanel(fewCharacters);

    // Accéder au JScrollPane qui contient le gridPanel
    JScrollPane scrollPane = (JScrollPane) smallGridPanel.getComponent(0);
    
    // Accéder au JPanel qui est contenu dans le JScrollPane (le gridPanel)
    JPanel grid = (JPanel) scrollPane.getViewport().getView();
    
    // Vérifier que la grille contient 25 composants (il y a des panneaux vides)
    assertEquals(grid.getComponentCount(), 25); 
}

    // Test de l'affichage correct des personnages lorsque la page est mise à jour
    @Test
void testUpdateGridOnPageChange() {
    // Créer un CharacterGridPanel avec un certain nombre de personnages
    List<CharacterInfo> characters = Arrays.asList(
            new CharacterInfo("Spider-Man", "Peter Parker", "Spidey", "http://photo-url.com", "12/08/1962", "A friendly neighborhood Spider-Man.", 200, "Marvel Comics", "http://publisher-image.com"),
            new CharacterInfo("Iron Man", "Tony Stark", "Shellhead", "http://ironman-photo.com", "29/05/1963", "Genius billionaire philanthropist.", 150, "Marvel Comics", "http://ironman-publisher.com"),
            new CharacterInfo("Captain America", "Steve Rogers", "Cap", "http://cap-photo.com", "04/07/1941", "Super soldier with a shield.", 250, "Marvel Comics", "http://cap-publisher.com")
    );

    CharacterGridPanel gridPanel = new CharacterGridPanel(characters);

    // Accéder au JScrollPane qui contient le gridPanel
    JScrollPane scrollPane = (JScrollPane) gridPanel.getComponent(0);

    // Accéder au JPanel qui est contenu dans le JScrollPane (le gridPanel)
    JPanel grid = (JPanel) scrollPane.getViewport().getView();

    // On clique sur "Suivant" et on vérifie que la page change
    JButton nextButton = (JButton) ((JPanel) gridPanel.getComponent(1)).getComponent(2); // Le bouton "Suivant" se trouve dans le panneau de navigation
    nextButton.doClick(); // On clique sur le bouton "Suivant"

    // Après le clic, la page doit être avancée et la méthode updateGrid() doit être appelée
    // Vérifier qu'un composant supplémentaire a été ajouté dans la grille
    assertTrue(grid.getComponentCount() > 0); // Assurez-vous que des personnages supplémentaires sont affichés après le changement de page


}

}
