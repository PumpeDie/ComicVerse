package fr.tse.fise2.model;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FavoriteManagerTest {

    private ComicInfo comic1;
    private ComicInfo comic2;

    @BeforeEach
    public void setUp() {
        // Initialiser les comics pour les tests
        comic1 = new ComicInfo("Comic 1", "url1", null, "url1", null, "deck1", "description1", "2024-12-01");
        comic2 = new ComicInfo("Comic 2", "url2", null, "url2", null, "deck2", "description2", "2024-12-02");

        // Réinitialiser les favoris avant chaque test
        FavoriteManager.resetFavorites();
    }

    @Test
    public void testAddComicToFavorites() {
        // Ajouter comic1 aux favoris
        FavoriteManager.addComicToFavorites(comic1);
        assertTrue(FavoriteManager.isFavorite(comic1)); // Vérifie que comic1 est bien dans les favoris
        assertEquals(1, FavoriteManager.getFavorites().size()); // Vérifie que la liste des favoris contient 1 comic
    }

    @Test
    public void testRemoveComicFromFavorites() {
        // Ajouter comic1 aux favoris
        FavoriteManager.addComicToFavorites(comic1);
        // Retirer comic1 des favoris
        FavoriteManager.removeComicFromFavorites(comic1);
        assertFalse(FavoriteManager.isFavorite(comic1)); // Vérifie que comic1 n'est plus dans les favoris
        assertEquals(0, FavoriteManager.getFavorites().size()); // Vérifie que la liste des favoris est vide
    }

    @Test
    public void testIsFavorite() {
        // Ajouter comic1 aux favoris
        FavoriteManager.addComicToFavorites(comic1);
        assertTrue(FavoriteManager.isFavorite(comic1)); // Vérifie que comic1 est bien dans les favoris
        assertFalse(FavoriteManager.isFavorite(comic2)); // Vérifie que comic2 n'est pas dans les favoris
    }

    @Test
    public void testResetFavorites() {
        // Ajouter plusieurs comics aux favoris
        FavoriteManager.addComicToFavorites(comic1);
        FavoriteManager.addComicToFavorites(comic2);
        assertEquals(2, FavoriteManager.getFavorites().size()); // Vérifie que la liste contient 2 comics

        // Réinitialiser les favoris
        FavoriteManager.resetFavorites();
        assertEquals(0, FavoriteManager.getFavorites().size()); // Vérifie que la liste est vide après la réinitialisation
    }
}
