package fr.tse.fise2.model;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Classe BoutonListeAchat
 * Classe à modifier pour gérer l'ajout des comics à la liste d'achat
 * 
 *  @autor Lauriane TUTALAMO
 */

public class BoutonListeAchats extends JButton {
    public BoutonListeAchats(ComicInfo comic) {
        super("Ajouter à la liste d'achats");
        
        // Action lorsque le bouton est cliqué
        addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Simuler l'ajout du comic à la liste d'achats
                System.out.println("Le comic " + comic.getName() + " a été ajouté à la liste d'achats.");
            }
        });
    }
}
