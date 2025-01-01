package fr.tse.fise2.ui.panels;

import fr.tse.fise2.model.Comic;
import fr.tse.fise2.ui.components.ComicCard;
import fr.tse.fise2.ui.components.CustomScrollBarUI;
import fr.tse.fise2.controller.FavoriteController;

import java.awt.*;
import javax.swing.*;
import java.util.List;


/**
 * Classe FavoritePanel
 * Cette classe représente un panneau qui affiche les comics ajoutés aux favoris sous forme de vignettes..
 * Elle permet d'ajouter, de supprimer et de filtrer les comics favoris.
 * 
 * @version 2.0
 * @author Lauriane TUTALAMO et *** ***
 */
public class FavoritePanel extends JPanel {

	private final JPanel favoritesGridPanel;        // Panneau pour afficher les comics favoris
	private final JTextField searchField;           // Barre de recherche pour filtrer les comics favoris
	private List<Comic> favorites;              	// Liste des comics favoris
	private final FavoriteController controller;    // Contrôleur pour gérer les favoris

	public FavoritePanel() {
		this.controller = new FavoriteController(); // Initialiser le contrôleur
		setLayout(new BorderLayout());

		// Panneau principal contenant les vignettes de comics
		favoritesGridPanel = new JPanel();
		favoritesGridPanel.setLayout(new GridLayout(0, 3, 10, 10)); // Grid avec 3 colonnes
		favoritesGridPanel.setBackground(Color.BLACK);

		// Ajouter le panneau de favoris dans un JScrollPane pour permettre le défilement
		JScrollPane scrollPane = CustomScrollBarUI.createScrollPane(favoritesGridPanel);
		add(scrollPane, BorderLayout.CENTER);

		// Barre de recherche
		// TODO: Modifier la barre de recherche pour qu'elle soit plus intuitive et plus efficace et si possible plus attrayante
		// TODO: Utiliser le LoaadingPanel pour le temps de chargement
		JPanel searchPanel = new JPanel(new BorderLayout());
		searchField = new JTextField();
		searchField.setToolTipText("Search for comics by name"); // Info-bulle pour la barre de recherche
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
	 * Charger les comics favoris et les afficher dans le panneau.
	 * Cette méthode est appelée à l'initialisation du panneau et après chaque ajout/suppression de favoris.
	 */
	public void loadFavorites() {
		// Vider le panneau avant de recharger les favoris
		favoritesGridPanel.removeAll();

		// Obtenir la liste des comics favoris
		favorites = controller.getFavorites();

		// Créer une vignette pour chaque comic dans la liste des favoris
		for (Comic comic : favorites) {
			ComicCard comicTile = new ComicCard(comic);
			favoritesGridPanel.add(comicTile);  // Ajouter la vignette au panneau
		}

		// Réactualiser l'affichage
		favoritesGridPanel.revalidate();
		favoritesGridPanel.repaint();
	}

	/**
	 * Méthode pour ajouter un comic aux favoris et mettre à jour l'affichage.
	 * Cette méthode appelle le contrôleur pour ajouter le comic aux favoris.
	 * @param comic Le comic à ajouter aux favoris.
	 */
	public void addComicToFavorites(Comic comic) {
		controller.addFavorite(comic);
		loadFavorites();    // Recharge les favoris après l'ajout
	}

	/**
	 * Méthode pour supprimer un comic des favoris et mettre à jour l'affichage.
	 * Cette méthode appelle le contrôleur pour supprimer le comic des favoris.
	 * @param comic Le comic à supprimer des favoris.
	 */
	public void removeComicFromFavorites(Comic comic) {
		controller.removeFavorite(comic);
		loadFavorites();    // Recharge les favoris après la suppression
	}

	/**
	 * Filtrer les comics favoris en fonction du texte de recherche.
	 * Cette méthode est appelée à chaque fois que l'utilisateur tape dans la barre de recherche.
	 */
	public void filterFavorites() {
		// TODO: Améliorer la méthode de filtrage pour qu'elle soit plus efficace
		// TODO: Faire un drop down plutôt que refresh tout le panel
		String searchText = searchField.getText().toLowerCase();    // Obtenir le texte de recherche
		List<Comic> filteredFavorites = controller.filterFavorites(searchText); // Filtrer les favoris

		favoritesGridPanel.removeAll();

		for (Comic comic : filteredFavorites) {
			ComicCard comicTile = new ComicCard(comic);
			favoritesGridPanel.add(comicTile);
		}

		favoritesGridPanel.revalidate();
		favoritesGridPanel.repaint();
	}

	/**
	 * Réinitialiser la recherche et afficher tous les comics favoris.
	 * Cette méthode est appelée lorsque l'utilisateur clique sur le bouton "Reset".
	 */
	public void resetSearch() {
		searchField.setText("");		// Effacer le texte de recherche
		loadFavorites();    			// Recharger tous les comics favoris
	}

	public List<Comic> getFavorites(){
		return favorites;
	}

	public JTextField getSearchField(){
		return searchField;
	}

	public JPanel getFavoritesGridPanel() {
		return favoritesGridPanel;
	}
}