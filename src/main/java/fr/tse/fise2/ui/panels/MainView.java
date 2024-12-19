package fr.tse.fise2.ui.panels;

import fr.tse.fise2.model.ComicsCharacter;

import java.util.List;

import javax.swing.JPanel;

/**
 * Interface pour la vue principale
 * 
 * @version 1.0
 * @author *** ***
 */
public interface MainView {
	void updateContentPanel(JPanel panel);
	void refreshAfterLogin();
	JPanel createSearchResultsPanel(List<ComicsCharacter> characters);
	void showError(String message);
}