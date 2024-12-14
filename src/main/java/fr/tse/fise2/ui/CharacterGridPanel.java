package fr.tse.fise2.ui;

import javax.swing.*;

import fr.tse.fise2.model.CharacterInfo;
import fr.tse.fise2.ui.components.CharacterTile;

import java.awt.*;
import java.util.List;
import java.awt.event.ActionEvent;
 import java.awt.event.ActionListener;

/*
 * Classe CharacterGridPanel
 * Cette classe permet d'aligner les vignettes des personnages dans un panel.
 * 
 * @autor Lauriane TUTALAMO
 */

 
 
 
 
 public class CharacterGridPanel extends JPanel {
     private static final int GRID_COLS = 5; // Nombre de colonnes fixes
     private static final int GRID_ROWS = 5; // Nombre de lignes fixes
     private static final int TILE_WIDTH = 200; // Largeur d'une vignette
     private static final int TILE_HEIGHT = 350; // Hauteur d'une vignette
     private static final int CHARACTERS_PER_PAGE = GRID_COLS * GRID_ROWS; // 25 personnages par page
 
     private List<CharacterInfo> characters; // Liste des personnages
     private int currentPage = 0; // Page actuellement affichée
 
     private JPanel gridPanel; // Panneau de la grille
     private JLabel pageLabel; // Label pour afficher le numéro de page
 
     public CharacterGridPanel(List<CharacterInfo> characters) {
         this.characters = characters;
 
         setLayout(new BorderLayout());
 
         // Créer le panneau de la grille
         gridPanel = new JPanel(new GridLayout(GRID_ROWS, GRID_COLS, 20, 20));
         updateGrid(); // Afficher les personnages de la première page
 
         // Ajouter le panneau de la grille à un JScrollPane
         JScrollPane scrollPane = new JScrollPane(gridPanel);
         scrollPane.setPreferredSize(new Dimension(1000, 800));
         add(scrollPane, BorderLayout.CENTER);
 
         // Créer le panneau de navigation
         JPanel navigationPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
         JButton prevButton = new JButton("← Previous");
         JButton nextButton = new JButton("Next →");
         pageLabel = new JLabel(); // Affiche le numéro de page
         updatePageLabel();
 
         // Action pour le bouton "Précédent"
         prevButton.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 if (currentPage > 0) {
                     currentPage--;
                     updateGrid();
                     updatePageLabel();
                 }
             }
         });
 
         // Action pour le bouton "Suivant"
         nextButton.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 if ((currentPage + 1) * CHARACTERS_PER_PAGE < characters.size()) {
                     currentPage++;
                     updateGrid();
                     updatePageLabel();
                 }
             }
         });
 
         // Ajouter les boutons et le label au panneau de navigation
         navigationPanel.add(prevButton);
         navigationPanel.add(pageLabel);
         navigationPanel.add(nextButton);
 
         // Ajouter le panneau de navigation en bas
         add(navigationPanel, BorderLayout.SOUTH);
     }
 
     // Met à jour la grille pour afficher les personnages de la page actuelle
     private void updateGrid() {
         gridPanel.removeAll(); // Supprime tous les composants actuels
         int start = currentPage * CHARACTERS_PER_PAGE;
         int end = Math.min(start + CHARACTERS_PER_PAGE, characters.size());
 
         // Ajouter les personnages de la page actuelle
         for (int i = start; i < end; i++) {
             CharacterTile tile = new CharacterTile(characters.get(i));
             tile.setPreferredSize(new Dimension(TILE_WIDTH, TILE_HEIGHT));
             gridPanel.add(tile);
         }
 
         // Ajouter des panneaux vides pour compléter la grille si nécessaire
         int emptySlots = CHARACTERS_PER_PAGE - (end - start);
         for (int i = 0; i < emptySlots; i++) {
             JPanel emptyPanel = new JPanel();
             emptyPanel.setPreferredSize(new Dimension(TILE_WIDTH, TILE_HEIGHT));
             emptyPanel.setOpaque(false); // Transparence pour les panneaux vides
             gridPanel.add(emptyPanel);
         }
 
         gridPanel.revalidate();
         gridPanel.repaint();
     }
 
     // Met à jour le label de la page
     private void updatePageLabel() {
         int totalPages = (int) Math.ceil((double) characters.size() / CHARACTERS_PER_PAGE);
         pageLabel.setText("Page " + (currentPage + 1) + " / " + totalPages);
     }

    public Integer getCurrentPage() {
        return currentPage;

    }
 }
 