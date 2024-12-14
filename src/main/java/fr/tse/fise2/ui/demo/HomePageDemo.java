package fr.tse.fise2.ui.demo;

import javax.swing.*;

import fr.tse.fise2.model.User;
import fr.tse.fise2.ui.HomePage;
import fr.tse.fise2.ui.LoginFrame;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


/**
 * Classe HomePageDemo
 * Cette classe permet de visualiser l'interface complète de HomePage.
 * Elle initialise un utilisateur fictif et nettoie les ressources à la fin de la session.
 */
public class HomePageDemo {
    private JFrame frame;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HomePageDemo().show();
        });
    }

    public HomePageDemo() {
        // Initialise un utilisateur fictif
        LoginFrame.loggedInUser = new User("demo", "demo");
        System.out.println("Utilisateur fictif connecté : " + LoginFrame.loggedInUser.getUsername());

        // Initialise la fenêtre principale
        initializeFrame();

    
    }

    private void initializeFrame() {
        frame = new JFrame("ComicVERSE - HomePage Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1024, 768);
        frame.setLocationRelativeTo(null);

        // Ajouter une instance de HomePage comme contenu principal
        HomePage homePage = new HomePage();
        frame.setContentPane(homePage);

        // Ajouter un écouteur pour gérer la fermeture de la fenêtre
        addWindowListener();
    }


    private void addWindowListener() {
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                cleanupDemo();
            }
        });
    }

    private void cleanupDemo() {
        // Réinitialise l'utilisateur fictif
        if (LoginFrame.loggedInUser != null) {
            System.out.println("Déconnexion de l'utilisateur : " + LoginFrame.loggedInUser.getUsername());
            LoginFrame.loggedInUser = null;
        }

        // Autres opérations de nettoyage si nécessaire
        System.out.println("Démo terminée. Ressources nettoyées.");
    }

    public void show() {
        frame.setVisible(true);
    }
}

