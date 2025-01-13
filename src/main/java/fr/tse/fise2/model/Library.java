package fr.tse.fise2.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import fr.tse.fise2.db.DatabaseManager;
import fr.tse.fise2.ui.LoginFrame;
import fr.tse.fise2.ui.panels.LibraryPanel;



public class Library {
	
	// Liste statique représentant la bibliothèque
    private static List<Comic> comicsLibrary=new ArrayList<>() ;
    private static final Logger LOGGER = Logger.getLogger(LoginFrame.class.getName());
    private static DatabaseManager dbManager=new DatabaseManager();

    
	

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

	public static List<Comic> getComicsLibrary() {
        return comicsLibrary;
    }

    public static List<Integer> getComicsID(){
        List<Integer> listId=new ArrayList<>();
        for(Comic comic :ComicManager.getComicsList()){
            listId.add(comic.getId());
        }
        return listId;

    }
    
    public static void setComicsLibrary(List<Comic> newComicsLibrary) {
        // Replace the current list with the new one
        comicsLibrary = newComicsLibrary;
    }

   
	
}	
	
