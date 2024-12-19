package fr.tse.fise2.controller;

import fr.tse.fise2.exception.ApiException;
import fr.tse.fise2.model.ComicsCharacter;
import fr.tse.fise2.service.SearchService;
import fr.tse.fise2.ui.panels.MainView;

import java.util.List;

/**
 * Contrôleur principal de l'application
 * 
 * @version 1.0
 * @author *** ***
 */
public class MainController {
	private MainView mainview;
	private SearchService searchService;

	/**
	 * Constructeur du contrôleur principal
	 * @param mainPanel Référence à la page d'accueil
	 */
	public MainController(MainView mainview) throws ApiException {
		this.mainview = mainview;
		this.searchService = new SearchService();
	}

	/**
	 * Méthode appelée lorsqu'un utilisateur effectue une recherche
	 * @param query Requête de recherche
	 */
	public void performSearch(String query) {
		if (query == null || query.trim().isEmpty()) {
			mainview.showError("Please enter a search query");
			return;
		}

		try {
			List<ComicsCharacter> characters = searchService.searchCharacters(query);
			mainview.updateContentPanel(mainview.createSearchResultsPanel(characters));
		} catch (ApiException e) {
			mainview.showError("Error while searching characters: " + e.getMessage());
		}
	}

	/**
	 * Méthode appelée après la connexion d'un utilisateur
	 */
	public void refreshAfterLogin() {
		mainview.refreshAfterLogin();
	}
}