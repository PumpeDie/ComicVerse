package fr.tse.fise2.ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.model.FavoriteManager;
import fr.tse.fise2.model.User;

import fr.tse.fise2.ui.components.FavoritePanel;

public class FavoritePanelTest {

    private FavoritePanel favoritePanel;

    @BeforeEach
    public void setUp() {
        // Réinitialiser les favoris avant chaque test
        FavoriteManager.resetFavorites(); 
        favoritePanel = new FavoritePanel();
    }

    @Test
    public void testAddComicToFavorites() {
        // Création d'un utilisateur
        LoginFrame.loggedInUser = new User("demo", "demo");

        // Création d'un comic de test
        ComicInfo comic = new ComicInfo("Comic 1",  "https://example.com/supercomic1.jpg",
            Arrays.asList("Superhero1", "AdventurerX"),
            "https://example.com/api/comic1",
            Arrays.asList("Hero1", "Villain1", "Sidekick2"),
            "An exciting tale of a superhero's journey",
            "SuperComic Adventures is about a superhero who fights evil in a futuristic city...",
            "2023-10-01");

        // Ajouter le comic aux favoris
        favoritePanel.addComicToFavorites(comic);

        // Vérifier que le comic a bien été ajouté aux favoris
        List<ComicInfo> favorites = favoritePanel.getFavorites();
        assertTrue(favorites.contains(comic), "Le comic devrait être dans la liste des favoris.");

        // Vérifier que le boolean inFavorite est à true 
        assertTrue(comic.getInFavorite(), "Le comic devrait être marqué comme favori.");

         }



    @Test
    public void testRemoveComicFromFavorites() {
        ComicInfo comic = new ComicInfo("Comic 1", "https://example.com/comic1.jpg", null, null, null, null, null, null);
        favoritePanel.addComicToFavorites(comic);

        // Vérifier que le comic a bien été ajouté
        assertTrue(favoritePanel.getFavorites().contains(comic));

        // Supprimer le comic des favoris
        favoritePanel.removeComicFromFavorites(comic);

        // Vérifier que le comic a bien été supprimé
        assertFalse(favoritePanel.getFavorites().contains(comic), "Le comic devrait être retiré des favoris.");

        // Vérifier que le boolean inFavorite est à false 
        assertFalse(comic.getInFavorite(), "Le comic ne devrait pas être marqué comme favori.");

         
    }

    @Test
    public void testLoadFavorites() {
        // Arrange: Ajoutez quelques comics aux favoris
        ComicInfo comic1 = new ComicInfo("Comic 1", "https://example.com/comic1.jpg", null, null, null, null, null, null);
        ComicInfo comic2 = new ComicInfo("Comic 1", "https://example.com/comic1.jpg", null, null, null, null, null, null);
        
        FavoriteManager.addComicToFavorites(comic1);
        FavoriteManager.addComicToFavorites(comic2);

        // Créez le panneau des favoris
        FavoritePanel favoritePanel = new FavoritePanel();

        // Chargez les favoris
        favoritePanel.loadFavorites();

        // Assert: Vérifiez que le nombre de ComicTile dans le panneau est correct
        assertEquals(2, favoritePanel.getFavoritesGridPanel().getComponentCount());
    }


    @Test
    public void testFilterFavorites() {
        // Arrange: Ajoutez quelques comics aux favoris
        ComicInfo comic1 = new ComicInfo("Comic 1",  "https://example.com/supercomic1.jpg",
            Arrays.asList("Superhero1", "AdventurerX"),
            "https://example.com/api/comic1",
            Arrays.asList("Hero1", "Villain1", "Sidekick2"),
            "An exciting tale of a superhero's journey",
            "SuperComic Adventures is about a superhero who fights evil in a futuristic city...",
            "2023-10-01");

        ComicInfo comic2 = new ComicInfo("Comic 2", "https://example.com/mightyleague2.jpg",
            Arrays.asList("MightyHero", "Captain Victory"),
            "https://example.com/api/comic2",
            Arrays.asList("Champion1", "Villainess", "Supporter3"),
            "The greatest heroes of all time unite to stop a new threat",
            "Mighty League of Heroes follows the formation of a team of heroes working together to defeat a powerful enemy...",
            "2023-11-15");

        ComicInfo comic3 = new ComicInfo("Special Comic","https://example.com/chronicles3.jpg",
            Arrays.asList("KingdomExplorer", "The Last Monarch"),
            "https://example.com/api/comic3",
            Arrays.asList("ExplorerX", "MysteriousSorcerer"),
            "An epic tale of a forgotten kingdom and its rise from the ashes",
            "Chronicles of the Lost Kingdom unveils the history of an ancient, forgotten kingdom and its quest to reclaim its former glory...",
            "2024-01-30");

        FavoriteManager.addComicToFavorites(comic1);
        FavoriteManager.addComicToFavorites(comic2);
        FavoriteManager.addComicToFavorites(comic3);

        // Créez le panneau des favoris
        FavoritePanel favoritePanel = new FavoritePanel();

        // Chargez les favoris
        favoritePanel.loadFavorites();

        // Assert: Vérifiez que tous les favoris sont chargés initialement
        assertEquals(3, favoritePanel.getFavoritesGridPanel().getComponentCount());

        // Act: Appliquez un filtre
        favoritePanel.getSearchField().setText("Special");
        favoritePanel.filterFavorites();

        // Assert: Vérifiez que le nombre de ComicTile affichés après filtrage est correct
        assertEquals(1, favoritePanel.getFavoritesGridPanel().getComponentCount());
    }

}
