package fr.tse.fise2.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fr.tse.fise2.db.DatabaseManager;
import fr.tse.fise2.ui.LoginFrame;

public class ShoppingList {

    //private static List<Comic> shoppingList=new ArrayList<>() ;
    private static DatabaseManager dbManager=new DatabaseManager();


     // Méthode pour ajouter un comic à la liste d'achat 
   /**  public static void addComicToShoppingList(Comic comic) {
        if (!isInShoppingList(comic)) {
            shoppingList.add(comic);
            //comic.setInLibrary(true);
            //LibraryPanel.addComicCard(comic);
            

            try {
			DatabaseManager.executeInTransaction(conn -> {
				dbManager.addComicToLibrary(conn, comic,LoginFrame.getLoggedInUser());
				
				
			});
		} catch (SQLException ex) {
			//LOGGER.severe("Erreur d'ajout " + ex.getMessage());// pas necessaire
		}

            
        }
    }**/

    // Méthode pour retirer un comic des favoris
    /**public static void removeComicFromShoppingList(Comic comic) {
        if (comic..remove(comic)) {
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

    public static List<Comic> getShoppingList() {
        return shoppingList;
    }


    public static boolean isInShoppingList(Comic comic) {
		return getComicsID().contains(comic.getId());	
	}

    public static List<Integer> getComicsID(){
        List<Integer> listId=new ArrayList<>();
        for(Comic comic :getShoppingList()){
            listId.add(comic.getId());
        }
        return listId;

    }


    public static void setComicsLibrary(List<Comic> newComicsLibrary) {
        // Replace the current list with the new one
        comicsLibrary = newComicsLibrary;
    }
**/

}
