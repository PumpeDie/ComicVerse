package fr.tse.fise2.model;

import java.io.File;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

import javax.swing.JOptionPane;

import fr.tse.fise2.db.DatabaseManager;
import fr.tse.fise2.ui.LoginFrame;

/**
 * Classe représentant la bibliothèque de l'utilisateur
 * 
 * @version 1.0
 */
public class Library {
	
	// Liste statique représentant la bibliothèque
    private static List<Comic> libraryList;
    private static final Logger LOGGER = Logger.getLogger(LoginFrame.class.getName());
    private static DatabaseManager dbManager=new DatabaseManager();

    // Initialisation du logger
    static {
        try {
            // Créez le dossier log s'il n'existe pas
            File logDir = new File("./logs");
            if (!logDir.exists()) {
                logDir.mkdir();
            }
            
            // Configurez le FileHandler pour enregistrer les logs dans un fichier
            FileHandler fileHandler = new FileHandler("./logs/library.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
            LOGGER.config("Logger initialisé avec succès.");
        } catch (IOException e) {
            LOGGER.severe("Erreur lors de la configuration du FileHandler : " + e.getMessage());
        }
    }

	public static void  readingStatus(Comic comic) {
		
		String[] options = {"Planned to read", "Currently reading", "Completed"};
        int choice = JOptionPane.showOptionDialog(
        null,
        "Select the reading status of the comic:",
        "Choose a reading status",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.INFORMATION_MESSAGE,
        null, // No icon
        options, // The three options to choose from
        options[0] // Default option ("Planned to read")
        );

        // Handle the choice
        if (choice != -1) { // -1 means the user closed the dialog without making a choice
            
        }
        comic.setReadingStatus(choice);
        
        //System.out.println("Le comic " + comic.getName() + " a été ajouté à la bibliothèque.");
	}
	
    /* 
	 // Méthode pour ajouter un comic aux favoris
    public static void addComicToLibrary(Comic comic) {
        if (!isInLibrary(comic)) {
            //comicsLibrary.add(comic);
            comic.setInLibrary(true);
            ComicManager.addComic(comic);
           
            LibraryPanel.addComicCard(comic);
            

            try {
			DatabaseManager.executeInTransaction(conn -> {
				dbManager.addComicToLibrary(conn, comic,LoginFrame.getLoggedInUser());
				
				
			});
		} catch (SQLException ex) {
			LOGGER.severe("Erreur d'ajout " + ex.getMessage());// pas necessaire
		}

            
        }
    }

    // Méthode pour retirer un comic des favoris
    public static void removeComicFromLibrary(Comic comic) {
        if (ComicManager.getComicsList().remove(comic)) {
            comic.setInLibrary(false);
            LibraryPanel.removeComicCard(comic);

            try {
                DatabaseManager.executeInTransaction(conn -> {
                    dbManager.deleteComicInLibrary(conn, comic,LoginFrame.getLoggedInUser());
                    
                });
            } catch (SQLException ex) {
                LOGGER.severe("Erreur pour supprimer " + ex.getMessage());// pas necessaire
            }
            
        }
    }
        */

    
	
	public static boolean isInLibrary(Comic comic) {
		return getComicsID().contains(comic.getId());	
	}

    // Méthode pour récupérer la liste des comics dans la bibliothèque
    public static List<Integer> getComicsID(){
        List<Integer> listId=new ArrayList<>();
        for(Comic comic :ComicManager.getComicsList()){
            listId.add(comic.getId());
        }
        return listId;
    }

    // Méthode pour reset la bibliothèque
    public static void resetLibrary() {
        if (libraryList != null) {
            libraryList.clear();
        }
    }
}