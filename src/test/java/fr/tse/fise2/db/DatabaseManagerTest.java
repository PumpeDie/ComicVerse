package fr.tse.fise2.db;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;

public class DatabaseManagerTest {

    private static final Path DB_PATH = Paths.get("data", "comicvine.db");

    @BeforeEach
    void setUp() throws Exception {
        // Supprimer la BDD si elle existe
        Files.deleteIfExists(DB_PATH);
    }

    @AfterEach
    void tearDown() throws Exception {
        // Fermer la connexion après chaque test
        DatabaseManager.closeConnection();
    }

    @Test
    void testInitConnection() {
        assertDoesNotThrow(() -> {
            DatabaseManager.initConnection();
            assertTrue(Files.exists(DB_PATH), "Le fichier de BDD devrait exister");
        });
    }

    @Test
    void testGetConnection() {
        assertDoesNotThrow(() -> {
            Connection conn = DatabaseManager.getConnection();
            assertNotNull(conn, "La connexion ne devrait pas être null");
            assertFalse(conn.isClosed(), "La connexion ne devrait pas être fermée");
        });
    }

    @Test
    void testCloseConnection() {
        assertDoesNotThrow(() -> {
            DatabaseManager.initConnection();
            Connection conn = DatabaseManager.getConnection();
            DatabaseManager.closeConnection();
            assertTrue(conn.isClosed(), "La connexion devrait être fermée");
        });
    }
}