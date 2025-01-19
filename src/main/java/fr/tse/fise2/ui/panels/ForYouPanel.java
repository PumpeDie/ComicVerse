package fr.tse.fise2.ui.panels;

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

import fr.tse.fise2.model.Comic;
import fr.tse.fise2.ui.components.ComicCard;
import fr.tse.fise2.model.ComicManager;
import fr.tse.fise2.model.ComicsCharacter;

/**
 * Panel to display recommended comics based on the user's library.
 * Recommendations are based on comics that share the same characters as those in the user's library.
 * 
 * @author Anthony SILVA-RAYNAL
 */
public class ForYouPanel extends JPanel {
    private JPanel comicsGridPanel;
    private JScrollPane scrollPane;

    public ForYouPanel() {
        setLayout(new BorderLayout());
        initializeComponents();
        loadRecommendedComics();
    }

    private void initializeComponents() {
        comicsGridPanel = new JPanel();
        comicsGridPanel.setLayout(new GridLayout(0, 3, 10, 10)); // 3 columns with spacing

        scrollPane = new JScrollPane(comicsGridPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadRecommendedComics() {
        List<Comic> userLibrary = new ArrayList<>();
        for (Comic comic : ComicManager.getComicsList()) {
            if (ComicManager.isComicInLibrary(comic)) {
                userLibrary.add(comic);
            }
        }
        Set<ComicsCharacter> characters = new HashSet<>();

        // Extract unique characters from the user's library
        for (Comic comic : userLibrary) {
            characters.addAll(comic.getCharacters());
        }

        Set<Comic> recommendedComics = new HashSet<>();

        // Fetch comics that share the same characters
        for (ComicsCharacter character : characters) {
            List<Comic> comicsWithCharacter = ComicManager.getComicsByCharacter(character);
            recommendedComics.addAll(comicsWithCharacter);
        }

        // Remove comics already in the user's library
        recommendedComics.removeAll(userLibrary);

        // Populate the grid with recommended comics
        for (Comic comic : recommendedComics) {
            ComicCard comicCard = new ComicCard(comic);
            comicsGridPanel.add(comicCard);
        }

        // Refresh the UI
        comicsGridPanel.revalidate();
        comicsGridPanel.repaint();
    }

    // Optional: Method to refresh recommendations when library changes
    public void refreshRecommendations() {
        comicsGridPanel.removeAll();
        loadRecommendedComics();
    }
}
