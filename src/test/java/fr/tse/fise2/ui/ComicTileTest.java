package fr.tse.fise2.ui;

import fr.tse.fise2.model.ComicInfo;
import fr.tse.fise2.model.User;
import fr.tse.fise2.ui.components.ComicTile;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComicTileTest {

    @BeforeEach
    void setUp() {
        LoginFrame.loggedInUser = null; // Reset état utilisateur
    }
    
    @Test
    void shouldCreateComicTileWithoutUser() {
        ComicInfo comic = new ComicInfo("Test Comic", "", List.of(), "", List.of(), "", "", "");
        ComicTile tile = new ComicTile(comic);
        
        assertNotNull(tile);
        assertFalse(tile.hasUserButtons(), "Ne devrait pas avoir de boutons utilisateur");
    }
    
    @Test
    void shouldCreateComicTileWithUser() {
        User testUser = new User("testUser", "password");
        LoginFrame.loggedInUser = testUser;
        ComicInfo comic = new ComicInfo("Test Comic", "", List.of(), "", List.of(), "", "", "");
        
        ComicTile tile = new ComicTile(comic);
        
        assertTrue(tile.hasUserButtons(), "Devrait avoir des boutons utilisateur");
    }
    
    @Test
    void shouldDisplayComicName() {
        String expectedName = "Test Comic";
        ComicInfo comic = new ComicInfo(expectedName, "", List.of(), "", List.of(), "", "", "");
        
        ComicTile tile = new ComicTile(comic);
        
        assertEquals(expectedName, tile.getComicName());
        assertEquals(expectedName, tile.getNameButton().getText());
    }
}