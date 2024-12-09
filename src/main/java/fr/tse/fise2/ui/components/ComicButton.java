package fr.tse.fise2.ui.components;

import fr.tse.fise2.model.ComicInfo;

import javax.swing.*;
import java.awt.event.ActionListener;

/**
 * Classe ComicButton
 * Cette classe permet de créer des boutons pour les comics.
 * Elle peut servir de modèle pour tous les boutons à afficher.
 * 
 * @autor Lauriane TUTALAMO & *** ***
 */
public class ComicButton extends JButton {

    private final ComicInfo comic;
    private final ButtonType type;
    
    // Enumération des types de boutons
    public enum ButtonType {
        FAVORITE("Ajouter aux favoris"),
        LIBRARY("Ajouter à la bibliothèque"),
        WISHLIST("Ajouter à la liste d'achats");

        private final String label;

        ButtonType(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    public ComicButton(ComicInfo comic, ButtonType type) {
        super(type.getLabel());
        this.comic = comic;
        this.type = type;
        
        addActionListener(createActionListener());
    }

    protected ActionListener createActionListener() {
        return e -> {
            switch (type) {
                case FAVORITE:
                    handleFavorite();
                    break;
                case LIBRARY:
                    handleLibrary();
                    break;
                case WISHLIST:
                    handleWishlist();
                    break;
            }
        };
    }

    private void handleFavorite() {
        // Simuler l'ajout du comic aux favoris
        System.out.println("Le comic " + comic.getName() + " a été ajouté aux favoris.");
    }

    private void handleLibrary() {
        // Simuler l'ajout du comic à la bibliothèque
        System.out.println("Le comic " + comic.getName() + " a été ajouté à la bibliothèque.");
    }

    private void handleWishlist() {
        // Simuler l'ajout du comic à la liste d'achats
        System.out.println("Le comic " + comic.getName() + " a été ajouté à la liste d'achats.");
    }
}