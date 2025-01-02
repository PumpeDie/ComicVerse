package fr.tse.fise2.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import javax.swing.JOptionPane;

import fr.tse.fise2.db.DatabaseManager;
import fr.tse.fise2.ui.LoginFrame;



public class Library {
	
	// Liste statique représentant la bibliothèque
    private static List<Comic> comicsLibrary=new ArrayList<>() ;
    private static final Logger LOGGER = Logger.getLogger(LoginFrame.class.getName());
    private static DatabaseManager dbManager=new DatabaseManager();

    
	

	public static void  readingStatus(Comic comic) {
		
		String[] options = {"Lecture prévue","En cours de lecture", "Lecture finie"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Sélectionnez l'état de lecture du comic:",
                "Choisir un statut de lecture",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null, // No icon
                options, // The three options to choose from
                options[0] // Default option ("Lecture prévue")
        );
        // Handle the choice
        if (choice != -1) { // -1 means the user closed the dialog without making a choice
            
        }
        comic.setReadingStatus(choice);
        
        //System.out.println("Le comic " + comic.getName() + " a été ajouté à la bibliothèque.");
	}
	
	 // Méthode pour ajouter un comic aux favoris
    public static void addComicToLibrary(Comic comic) {
        if (!isInLibrary(comic)) {
            comicsLibrary.add(comic);
            comic.setInLibrary(true);

            try {
			DatabaseManager.executeInTransaction(conn -> {
				dbManager.addComicToLibrary(conn, comic,LoginFrame.getLoggedInUser());
				
				
			});
		} catch (SQLException ex) {
			LOGGER.severe("Erreur d'ajout " + ex.getMessage());// pas necessaire
		}

            //updateFavoritePanel(); // Rafraîchir le panneau des favoris
        }
    }

    // Méthode pour retirer un comic des favoris
    public static void removeComicFromLibrary(Comic comic) {
        if (comicsLibrary.remove(comic)) {
            comic.setInLibrary(false);

            try {
                DatabaseManager.executeInTransaction(conn -> {
                    dbManager.deleteComicInLibrary(conn, comic,LoginFrame.getLoggedInUser());
                    
                });
            } catch (SQLException ex) {
                LOGGER.severe("Erreur pour supprimer " + ex.getMessage());// pas necessaire
            }
    
            //updateFavoritePanel(); // Rafraîchir le panneau des favoris
        }
    }

    // TODO: méthode pour initialiser la liste de la bibliothèque
    // en faisant recours à une methode qui prend en entrée une liste d'id et une liste de reading status
    // et qui va remplir la liste de la bibliothèque. méthode qui est appelé au moment de la connexion

	
	public static boolean isInLibrary(Comic comic) {
		return comicsLibrary.contains(comic);		
	}

	public static List<Comic> getComicsLibrary() {
        return comicsLibrary;
    }
    public static void setComicsLibrary(List<Comic> newComicsLibrary) {
        // Replace the current list with the new one
        comicsLibrary = newComicsLibrary;
    }

   
	
}	
	
