package fr.tse.fise2.ui;

import javax.swing.*;

import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.model.User;

import java.awt.BorderLayout;
/*
 * Classe AffichageComicTile
 * Cette classe permet de visualiser une vignette pour les comics pour le design.
 * Elle pourra être supprimer à long terme.
 * 
 *  @autor Lauriane TUTALAMO
 */


public class AffichageComicTile {
    public static void main(String[] args) {
        // Créer un comic fictif
        ComicInfo comic = new ComicInfo(
            "Amazing Spider-Man #1",                 // Nom du comic
            "https://example.com/spiderman.jpg"
        );

        // Créer un utilisateur fictif (simuler la connexion) (mettre cette partie en commentaire pour voir la vignette en invité)
        User fakeUser = new User("fakeUser", "password");  // Utilisateur fictif
        LoginFrame.loggedInUser = fakeUser;  // Simuler l'utilisateur connecté 

    

        // Créer une fenêtre JFrame pour afficher le ComicTile
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 500);
        frame.setLayout(new BorderLayout());

        // Ajouter un panneau ComicTile avec un comic fictif
        ComicTile comicTile = new ComicTile(comic);
        frame.add(comicTile, BorderLayout.CENTER);

        // Rendre la fenêtre visible
        frame.setVisible(true);
    }
}
