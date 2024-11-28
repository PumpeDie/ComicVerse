package fr.tse.fise2.SearchCharacter;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CharacterGridFrame extends JFrame {
    private static final int GRID_COLS = 5; // Nombre de colonnes
    private static final int TILE_WIDTH = 200; // Taille de chaque vignette (fixe)
    private static final int TILE_HEIGHT = 350; // Taille de chaque vignette (fixe)


    public CharacterGridFrame(List<CharacterInfo> characters) {
        setTitle("Character Search Grid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Créer un panel pour la grille
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, GRID_COLS, 20, 20)); // 0 lignes, 5 colonnes, marges de 10px

        // Ajouter une vignette pour chaque personnage
        for (CharacterInfo character : characters) {
            CharacterTile tile = new CharacterTile(character);
            tile.setPreferredSize(new Dimension(TILE_WIDTH, TILE_HEIGHT)); // Fixer la taille des vignettes
            gridPanel.add(tile); // Ajouter la vignette à la grille
        }

        // Ajouter le panneau de la grille dans un JScrollPane pour permettre le défilement
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setPreferredSize(new Dimension(1000, 800)); // Taille du scroll pane

        // Ajouter le JScrollPane à la fenêtre
        add(scrollPane);

        // Configuration de la fenêtre
        setSize(1000, 800); // Taille de la fenêtre
        setLocationRelativeTo(null); // Centrer la fenêtre
        setVisible(true);
    }
}
