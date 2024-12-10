package fr.tse.fise2.model;

import java.util.ArrayList;
import java.util.List;



import fr.tse.fise2.ui.components.FavoritePanel;

public class FavoriteManager {

    // Liste statique représentant les favoris
    private static List<ComicInfo> favorites = new ArrayList<>();

    // Référence statique à l'instance de FavoritePanel
    private static FavoritePanel favoritePanel;

    // Méthode pour définir l'instance de FavoritePanel
    public static void setFavoritePanel(FavoritePanel panel) {
        favoritePanel = panel;
    }

    // Méthode pour ajouter un comic aux favoris
    public static void addComicToFavorites(ComicInfo comic) {
        if (!isFavorite(comic)) {
            favorites.add(comic);
            comic.setInFavorite(true);
            updateFavoritePanel(); // Rafraîchir le panneau des favoris
        }
    }

    // Méthode pour retirer un comic des favoris
    public static void removeComicFromFavorites(ComicInfo comic) {
        if (favorites.remove(comic)) {
            comic.setInFavorite(false);
            updateFavoritePanel(); // Rafraîchir le panneau des favoris
        }
    }

    // Méthode pour récupérer la liste des comics favoris
    public static List<ComicInfo> getFavorites() {
        return favorites;
    }

    // Méthode pour vérifier si un comic est déjà dans les favoris
    public static boolean isFavorite(ComicInfo comic) {
        return favorites.contains(comic);
    }

    // Méthode pour réinitialiser les favoris (vider la liste)
    public static void resetFavorites() {
        favorites.clear();
        updateFavoritePanel(); // Rafraîchir le panneau des favoris
        System.out.println("Les favoris ont été réinitialisés.");
    }

    // Méthode pour mettre à jour dynamiquement le panneau des favoris
    private static void updateFavoritePanel() {
        if (favoritePanel != null) {
            favoritePanel.loadFavorites(); // Utiliser la méthode existante dans FavoritePanel
        }
    }
}



