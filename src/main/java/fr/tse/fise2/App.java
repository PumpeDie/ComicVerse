package fr.tse.fise2;

import java.io.IOException;
import java.util.logging.LogManager;

import fr.tse.fise2.ui.MainWindow;

/**
 * Point d'entrée de l'application
 * 
 */
public class App {
    public static void main(String[] args) {
        try {
            // Charger la configuration du logger
            LogManager.getLogManager().readConfiguration(
                App.class.getClassLoader().getResourceAsStream("logging.properties")
            );
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // Initialize the main application window which will show the home page
        new MainWindow();
    }
}