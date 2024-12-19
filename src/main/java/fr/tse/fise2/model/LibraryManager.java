package fr.tse.fise2.model;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;



public class LibraryManager {
	
	// Liste statique représentant la bibliothèque
    private static List<ComicInfo> comicsLibrary = new ArrayList<>();


	
	
	
	public static void  readingStatus(ComicInfo comic) {
		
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
    public static void addComicToLibrary(ComicInfo comic) {
        if (!isInLibrary(comic)) {
            comicsLibrary.add(comic);
            comic.setInLibrary(true);
            //updateFavoritePanel(); // Rafraîchir le panneau des favoris
        }
    }

    // Méthode pour retirer un comic des favoris
    public static void removeComicFromLibrary(ComicInfo comic) {
        if (comicsLibrary.remove(comic)) {
            comic.setInLibrary(false);
            //updateFavoritePanel(); // Rafraîchir le panneau des favoris
        }
    }

	
	public static boolean isInLibrary(ComicInfo comic) {
		return comicsLibrary.contains(comic);		
	}

	public static List<ComicInfo> getComicsLibrary() {
        return comicsLibrary;
    }
	
}	
	
