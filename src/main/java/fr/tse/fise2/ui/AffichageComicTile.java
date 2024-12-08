package fr.tse.fise2.ui;

import javax.swing.*;
import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.model.User;
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/*
 * Classe AffichageComicTile
 * Cette classe permet de visualiser une vignette pour les comics pour le design.
 * Elle pourra être supprimée à long terme.
 * 
 *  @autor Lauriane TUTALAMO
 */

public class AffichageComicTile {

    public static void main(String[] args) {
        // Booléen pour déterminer si l'utilisateur est créé ou non
        boolean isUserCreated = true;  // Changez cette valeur pour tester les deux modes

        // Créer un comic fictif
        ComicInfo comic = new ComicInfo(
            "Amazing Spider-Man #1",                 // Nom du comic
            "https://example.com/spiderman.jpg"
        );

        // Mode utilisateur créé
        if (isUserCreated) {
            // Créer un utilisateur fictif (simuler la connexion)
            User fakeUser = new User("fakeUser", "password");  // Utilisateur fictif
            LoginFrame.loggedInUser = fakeUser;  // Simuler l'utilisateur connecté

            System.out.println("Utilisateur fictif créé : " + fakeUser.getUsername());
        }

        // Créer une fenêtre JFrame pour afficher le ComicTile
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 500);
        frame.setLayout(new BorderLayout());

        // Ajouter un panneau ComicTile avec un comic fictif
        ComicTile comicTile = new ComicTile(comic);
        frame.add(comicTile, BorderLayout.CENTER);

        // Ajouter un listener pour la fermeture de la fenêtre
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Si un utilisateur est connecté, on le supprime à la fermeture
                if (LoginFrame.loggedInUser != null) {
                    LoginFrame.loggedInUser = null;
                    System.out.println("Utilisateur fictif supprimé.");
                } else {
                    System.out.println("Mode invité : aucun utilisateur à supprimer.");
                }
            }
        });

        // Rendre la fenêtre visible
        frame.setVisible(true);
    }
}
