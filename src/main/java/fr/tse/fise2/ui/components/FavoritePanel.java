package fr.tse.fise2.ui.components;

import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.model.FavoriteManager;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


/**
 * Classe FavoritePanel
 * Cette classe représente un panneau qui affiche les comics ajoutés aux favoris sous forme de vignettes.
 */
public class FavoritePanel extends JPanel {

    // Panneau pour afficher les comics favoris
    private final JPanel favoritesGridPanel;

    // Barre de recherche pour filtrer les comics favoris
    private final JTextField searchField;

    // Liste des comics favoris
    private List<ComicInfo> favorites;

    public FavoritePanel() {
        setLayout(new BorderLayout());

        // Panneau principal contenant les vignettes de comics
        favoritesGridPanel = new JPanel();
        favoritesGridPanel.setLayout(new GridLayout(0, 3, 10, 10)); // Grid avec 3 colonnes
        favoritesGridPanel.setBackground(Color.BLACK);

        // Ajouter le panneau de favoris dans un JScrollPane pour permettre le défilement
        JScrollPane scrollPane = new JScrollPane(favoritesGridPanel);
        add(scrollPane, BorderLayout.CENTER);

        // Barre de recherche
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchField = new JTextField();
        searchField.setToolTipText("Rechercher un comic");
        searchField.addCaretListener(e -> filterFavorites()); // Filtrer les favoris lorsque l'utilisateur tape
        searchPanel.add(searchField, BorderLayout.CENTER);

        // Bouton reset/refresh (permet de mettre à jour le panel de favoris et de réinitialiser la recherche)
        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> resetSearch()); // Réinitialiser la recherche
        searchPanel.add(resetButton, BorderLayout.EAST);

        add(searchPanel, BorderLayout.NORTH);

        // Charger les favoris à l'initialisation du panneau
        loadFavorites();
    }

    /**
     * Charge les favoris dans le panneau sous forme de vignettes.
     * Cette méthode récupère la liste des favoris et crée une vignette (ComicTile) pour chaque comic.
     */
    public void loadFavorites() {
        // Vider le panneau avant de recharger les favoris
        favoritesGridPanel.removeAll();

        // Obtenir la liste des comics favoris
        favorites = FavoriteManager.getFavorites();

        // Créer une vignette pour chaque comic dans la liste des favoris
        for (ComicInfo comic : favorites) {
            
            ComicTile comicTile = new ComicTile(comic);
            
            favoritesGridPanel.add(comicTile); // Ajouter la vignette au panneau
        }

        // Réactualiser l'affichage
        favoritesGridPanel.revalidate();
        favoritesGridPanel.repaint();
    }

    /**
     * Méthode pour ajouter un comic aux favoris et mettre à jour l'affichage.
     * @param comic Le comic à ajouter aux favoris.
     */
    public void addComicToFavorites(ComicInfo comic) {
        FavoriteManager.addComicToFavorites(comic);
        loadFavorites(); // Recharge les favoris après l'ajout
    }

    /**
     * Méthode pour supprimer un comic des favoris et mettre à jour l'affichage.
     * @param comic Le comic à supprimer des favoris.
     */
    public void removeComicFromFavorites(ComicInfo comic) {
        // Appeler FavoriteManager pour retirer le comic des favoris
        FavoriteManager.removeComicFromFavorites(comic);

        // Recharge les favoris après la suppression
        loadFavorites();
    }

    /**
     * Filtrer les comics favoris en fonction du texte de recherche.
     * Cette méthode masque les comics qui ne correspondent pas à la recherche.
     */
    public void filterFavorites() {
        String searchText = searchField.getText().toLowerCase(); // Récupère le texte de la barre de recherche

        // Filtrer les comics qui correspondent au texte de recherche
        List<ComicInfo> filteredFavorites = favorites.stream()
                .filter(comic -> comic.getName().toLowerCase().contains(searchText)) // Filtre par titre
                .collect(Collectors.toList());

        // Vider le panneau avant de recharger les favoris filtrés
        favoritesGridPanel.removeAll();

        // Ajouter les comics filtrés dans le panneau
        for (ComicInfo comic : filteredFavorites) {
            ComicTile comicTile = new ComicTile(comic);

        
            favoritesGridPanel.add(comicTile); // Ajouter la vignette au panneau
        }

        // Réactualiser l'affichage
        favoritesGridPanel.revalidate();
        favoritesGridPanel.repaint();
    }

    /**
     * Réinitialiser la recherche et afficher tous les comics favoris.
     */
    public void resetSearch() {
        searchField.setText(""); // Effacer le texte de recherche
        loadFavorites(); // Recharger tous les comics favoris
    }

    public List<ComicInfo> getFavorites(){
        return favorites;
    }

    public JTextField getSearchField(){
        return searchField;
    }

    public JPanel getFavoritesGridPanel() {
        return favoritesGridPanel;
    }
    
    public static void main(String[] args) {
        // Initialiser la fenêtre principale
        JFrame frame = new JFrame("Comics Favoris");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600); // Taille de la fenêtre
        frame.setLayout(new BorderLayout());

        // Créer une liste de 10 faux comics avec des données fictives
        for (int i = 1; i <= 10; i++) {
            ComicInfo comic = new ComicInfo(
                    "Comic " + i,  // Nom
                    "https://example.com/comic" + i + ".jpg",  // Image URL
                    Arrays.asList("Alias " + i, "Alias " + (i + 1)),  // Alias
                    "https://example.com/comic" + i,  // URL API
                    Arrays.asList("Character " + i, "Character " + (i + 1)),  // Personnages associés
                    "Deck for comic " + i,  // Deck (description courte)
                    "This is a detailed description of Comic " + i + ".",  // Description complète
                    "2024-12-" + (i % 31 + 1)  // Date de couverture (varie selon le comic)
            );
            FavoriteManager.addComicToFavorites(comic); // Ajouter chaque comic aux favoris
        }

        // Créer et ajouter le panneau des favoris à la fenêtre
        FavoritePanel favoritePanel = new FavoritePanel();
        frame.add(favoritePanel, BorderLayout.CENTER);

        // Afficher la fenêtre
        frame.setVisible(true);
    }
}
