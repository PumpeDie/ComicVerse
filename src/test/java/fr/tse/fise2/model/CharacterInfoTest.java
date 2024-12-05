package fr.tse.fise2.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CharacterInfoTest {

    // Test pour vérifier que les getters renvoient les valeurs correctes
    @Test
    void testCharacterInfoGetters() {
        // Création d'un objet CharacterInfo
        CharacterInfo character = new CharacterInfo(
                "Spider-Man", 
                "Peter Parker", 
                "Spidey", 
                "http://photo-url.com", 
                "12/08/1962", 
                "A friendly neighborhood Spider-Man.", 
                200, 
                "Marvel Comics", 
                "http://publisher-image.com"
        );

        // Vérification des valeurs via les getters
        assertEquals("Spider-Man", character.getHeroName());
        assertEquals("Peter Parker", character.getRealName());
        assertEquals("Spidey", character.getAliases());
        assertEquals("http://photo-url.com", character.getPhotoUrl());
        assertEquals("12/08/1962", character.getBirthDate());
        assertEquals("A friendly neighborhood Spider-Man.", character.getShortDescription());
        assertEquals(200, character.getIssueCount());
        assertEquals("Marvel Comics", character.getPublisherName());
        assertEquals("http://publisher-image.com", character.getPublisherImage());
    }

    // Test pour vérifier le comportement du toString() quand les valeurs sont non nulles
    @Test
    void testCharacterInfoToString() {
        CharacterInfo character = new CharacterInfo(
                "Spider-Man", 
                "Peter Parker", 
                "Spidey", 
                "http://photo-url.com", 
                "12/08/1962", 
                "A friendly neighborhood Spider-Man.", 
                200, 
                "Marvel Comics", 
                "http://publisher-image.com"
        );

        String expectedToString = "Character Information:\n" +
                "----------------------\n" +
                "Hero Name: Spider-Man\n" +
                "Real Name: Peter Parker\n" +
                "Aliases: Spidey\n" +
                "Photo URL: http://photo-url.com\n" +
                "Birth Date: 12/08/1962\n" +
                "Short Description: A friendly neighborhood Spider-Man.\n" +
                "Issue Count: 200\n" +
                "Publisher: Marvel Comics\n" +
                "Publisher Image URL: http://publisher-image.com\n";

        assertEquals(expectedToString, character.toString());
    }

    // Test pour vérifier le comportement du toString() quand les valeurs sont nulles
    @Test
    void testCharacterInfoToStringWithNullValues() {
        // Création d'un objet CharacterInfo avec des valeurs nulles
        CharacterInfo character = new CharacterInfo(
                null, 
                null, 
                null, 
                null, 
                null, 
                null, 
                0, 
                null, 
                null
        );

        String expectedToString = "Character Information:\n" +
                "----------------------\n" +
                "Hero Name: Inconnu\n" +
                "Real Name: Inconnu\n" +
                "Aliases: Aucun alias\n" +
                "Photo URL: Aucune photo\n" +
                "Birth Date: Inconnue\n" +
                "Short Description: Aucune description\n" +
                "Issue Count: 0\n" +
                "Publisher: Inconnu\n" +
                "Publisher Image URL: Aucune image\n";

        assertEquals(expectedToString, character.toString());
    }

    // Test pour vérifier la gestion d'un caractère avec issueCount égal à zéro
    @Test
    void testCharacterInfoWithZeroIssueCount() {
        CharacterInfo character = new CharacterInfo(
                "Iron Man", 
                "Tony Stark", 
                "Shellhead", 
                "http://ironman-photo-url.com", 
                "29/05/1963", 
                "A wealthy businessman and inventor.", 
                0, 
                "Marvel Comics", 
                "http://ironman-publisher-image.com"
        );

        assertEquals(0, character.getIssueCount());
    }

    // Test pour vérifier que la méthode toString() gère correctement les caractères avec des valeurs "vides"
    @Test
    void testCharacterInfoWithEmptyValues() {
        CharacterInfo character = new CharacterInfo("Hulk", null, null,null,null,null,0,null,null
        );

        String expectedToString = "Character Information:\n" +
                "----------------------\n" +
                "Hero Name: Hulk\n" +
                "Real Name: Inconnu\n" +
                "Aliases: Aucun alias\n" +
                "Photo URL: Aucune photo\n" +
                "Birth Date: Inconnue\n" +
                "Short Description: Aucune description\n" +
                "Issue Count: 0\n" +
                "Publisher: Inconnu\n" +
                "Publisher Image URL: Aucune image\n";

        assertEquals(expectedToString, character.toString());
    }
}
