package fr.tse.fise2.db;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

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
        // Vérifier que le fichier de BDD est créé et que la connexion est établie
        assertDoesNotThrow(() -> {
            DatabaseManager.initConnection();
            assertTrue(Files.exists(DB_PATH), "Le fichier de BDD devrait exister");
        });
    }

    @Test
    void testGetConnection() {
        // Vérifier que la connexion n'est pas null et qu'elle n'est pas fermée
        assertDoesNotThrow(() -> {
            Connection conn = DatabaseManager.getConnection();
            assertNotNull(conn, "La connexion ne devrait pas être null");
            assertFalse(conn.isClosed(), "La connexion ne devrait pas être fermée");
        });
    }

    @Test
    void testCloseConnection() {
        // Vérifier que la connexion est fermée après l'appel à closeConnection
        assertDoesNotThrow(() -> {
            DatabaseManager.initConnection();
            Connection conn = DatabaseManager.getConnection();
            DatabaseManager.closeConnection();
            assertTrue(conn.isClosed(), "La connexion devrait être fermée");
        });
    }

    @Test
    void testCheckPermissions() {
        // Vérifier que le dossier parent de la BDD est accessible en écriture
        Path dataDir = DB_PATH.getParent();
        assertDoesNotThrow(() -> {
            Files.createDirectories(dataDir);
            DatabaseManager.initConnection();
        });
    }

    @Test
    void testExecuteInTransaction() {
        // Vérifier que les requêtes SQL sont exécutées dans une transaction
        assertDoesNotThrow(() -> {
            DatabaseManager.initConnection();
            DatabaseManager.executeInTransaction(conn -> {
                try (Statement stmt = conn.createStatement()) {
                    stmt.executeUpdate("CREATE TABLE IF NOT EXISTS test (id INTEGER)");
                    stmt.executeUpdate("INSERT INTO test (id) VALUES (1)");
                }
            });
        });
    }

    @Test
    void testTransactionRollback() {
        // Vérifier que les requêtes SQL sont annulées en cas d'erreur
        assertThrows(SQLException.class, () -> {
            DatabaseManager.executeInTransaction(conn -> {
                try (Statement stmt = conn.createStatement()) {
                    stmt.executeUpdate("CREATE TABLE IF NOT EXISTS test (id INTEGER)");
                    // Cette requête devrait échouer
                    stmt.executeUpdate("INSERT INTO invalid_table (id) VALUES (1)");
                }
            });
        });
    }
}