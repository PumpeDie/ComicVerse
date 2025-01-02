package fr.tse.fise2.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CharacterTest {
    // Constants pour éviter la duplication
    private static final String HERO_NAME = "Spider-Man";
    private static final String REAL_NAME = "Peter Parker";
    private static final String ALIASES = "Spidey";
    private static final String PHOTO_URL = "http://photo-url.com";
    private static final String BIRTH_DATE = "12/08/1962";
    private static final String DESCRIPTION = "A friendly neighborhood Spider-Man.";
    private static final int ISSUE_COUNT = 200;
    private static final String PUBLISHER = "Marvel Comics";
    private static final String PUBLISHER_IMAGE = "http://publisher-image.com";

    private ComicsCharacter testCharacter;

    @BeforeEach
    void setUp() {
        testCharacter = new ComicsCharacter(
            HERO_NAME, REAL_NAME, ALIASES, PHOTO_URL, 
            BIRTH_DATE, DESCRIPTION, ISSUE_COUNT, 
            PUBLISHER, PUBLISHER_IMAGE
        );
    }

    // Test pour vérifier que les getters renvoient les valeurs correctes
    @Test
    void testCharacterInfoGetters() {
        // Vérification des valeurs via les getters
        assertEquals(HERO_NAME, testCharacter.getHeroName());
        assertEquals(REAL_NAME, testCharacter.getRealName());
        assertEquals(ALIASES, testCharacter.getAliases());
        assertEquals(PHOTO_URL, testCharacter.getPhotoUrl());
        assertEquals(BIRTH_DATE, testCharacter.getBirthDate());
        assertEquals(DESCRIPTION, testCharacter.getShortDescription());
        assertEquals(ISSUE_COUNT, testCharacter.getIssueCount());
        assertEquals(PUBLISHER, testCharacter.getPublisherName());
        assertEquals(PUBLISHER_IMAGE, testCharacter.getPublisherImage());
    }

    // Test pour vérifier le comportement du toString() quand les valeurs sont non nulles
    @Test
    void testCharacterInfoToString() {
        String expectedToString = "Character Information:\n" +
                "----------------------\n" +
                "Hero Name: " + HERO_NAME + "\n" +
                "Real Name: " + REAL_NAME + "\n" +
                "Aliases: " + ALIASES + "\n" +
                "Photo URL: " + PHOTO_URL + "\n" +
                "Birth Date: " + BIRTH_DATE + "\n" +
                "Short Description: " + DESCRIPTION + "\n" +
                "Issue Count: " + ISSUE_COUNT + "\n" +
                "Publisher: " + PUBLISHER + "\n" +
                "Publisher Image URL: " + PUBLISHER_IMAGE + "\n";
    
        assertEquals(expectedToString, testCharacter.toString());
    }

    // Test pour vérifier le comportement du toString() quand les valeurs sont nulles
    @Test
    void testCharacterInfoToStringWithNullValues() {
        // Création d'un objet CharacterInfo avec des valeurs nulles
        ComicsCharacter character = new ComicsCharacter(
                null, null, null, null, 
                null, null, 0, 
                null, null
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
        ComicsCharacter character = new ComicsCharacter(
            HERO_NAME, REAL_NAME, ALIASES, PHOTO_URL,
            BIRTH_DATE, DESCRIPTION, 0,
            PUBLISHER, PUBLISHER_IMAGE
        );
        assertEquals(0, character.getIssueCount());
    }

    // Test pour vérifier que la méthode toString() gère correctement les caractères avec des valeurs "vides"
    @Test
    void testCharacterInfoWithEmptyValues() {
        ComicsCharacter character = new ComicsCharacter(
            HERO_NAME, null, null, null,
            null, null, 0,
            null, null
        );
        String expectedToString = "Character Information:\n" +
                "----------------------\n" +
                "Hero Name: " + HERO_NAME + "\n" +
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
