package fr.tse.fise2.model;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Classe BoutonFavoris
 * Classe à modifier pour gérer l'ajout des comics aux favoris
 * 
 *  @autor Lauriane TUTALAMO
 */

public class BoutonFavoris extends JButton {
    public BoutonFavoris(ComicInfo comic) {
        super("Ajouter aux favoris");
        
        // Action lorsque le bouton est cliqué
        addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Simuler l'ajout du comic aux favoris
                System.out.println("Le comic " + comic.getName() + " a été ajouté aux favoris.");
            }
        });
    }
}
