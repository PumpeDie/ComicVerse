package fr.tse.fise2.model;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Classe BoutonBibliotheque
 * Classe à modifier pour gérer l'ajout des comics à la bibliothèque
 * 
 *  @autor Lauriane TUTALAMO
 */

public class BoutonBibliotheque extends JButton {
    public BoutonBibliotheque(ComicInfo comic) {
        super("Ajouter à la bibliothèque");
        
        // Action lorsque le bouton est cliqué
        addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Simuler l'ajout du comic à la bibliothèque
                System.out.println("Le comic " + comic.getName() + " a été ajouté à la bibliothèque.");
            }
        });
    }
}
