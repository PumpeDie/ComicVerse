package fr.tse.fise2.db;

import java.io.File;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe DatabaseManager
 * Cette classe permet de gérer la connexion à la base de données
 * Elle permet de gérer les requêtes SQL et de récupérer les données de la base de données
 * 
 * @version 1.0
 * @autor *** ***
 */
public class DatabaseManager {
    private static final Logger LOGGER = Logger.getLogger(DatabaseManager.class.getName());
    private static final String DB_DRIVER = "org.sqlite.JDBC";
    private static final String DB_NAME = "comicvine.db";
    private static final Path DB_PATH = Paths.get("data", DB_NAME);
    private static Connection connection;

    // Initialisation du logger
    static {
        try {
            // Créez le dossier log s'il n'existe pas
            File logDir = new File("./logs");
            if (!logDir.exists()) {
                logDir.mkdir();
            }

            // Configurez le FileHandler pour enregistrer les logs dans un fichier
            FileHandler fileHandler = new FileHandler("./logs/databasemanager.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
            LOGGER.config("Logger initialisé avec succès.");
        } catch (IOException e) {
            LOGGER.severe("Erreur lors de la configuration du FileHandler : " + e.getMessage());
        }
    }

    /**
     * Initialise la structure de la base de données en exécutant le script schema.sql
     * 
     * @throws SQLException si l'exécution du script échoue
     */
    private static void initializeDatabase() throws SQLException {
        try {
            String schema = new String(Files.readAllBytes(
                Paths.get("src", "main", "resources", "sql", "schema.sql")));
                
            try (Statement stmt = connection.createStatement()) {
                stmt.executeUpdate(schema);
            }
            LOGGER.info("Structure de la base de données initialisée");
        } catch (IOException e) {
            LOGGER.severe("Erreur lecture schema.sql : " + e.getMessage());
            throw new SQLException("Erreur initialisation BDD", e);
        }
    }

    /**
     * Vérifie les permissions d'écriture sur le dossier data
     * 
     * @throws SecurityException
     */
    private static void checkPermissions() throws SecurityException {
        Path dataDir = DB_PATH.getParent();
        if (!Files.isWritable(dataDir)) {
            LOGGER.severe("Permissions insuffisantes sur " + dataDir);
            throw new SecurityException("Droit d'écriture requis sur " + dataDir);
        }
    }

    /**
     * Initialise la connexion à la base de données SQLite
     * 
     * @throws SQLException si la connexion échoue
     */
    public static void initConnection() throws SQLException {
        try {
            // Créer le dossier data s'il n'existe pas
            Files.createDirectories(DB_PATH.getParent());

            // Vérifier les permissions d'écriture
            checkPermissions();
            
            // Charger le driver
            Class.forName(DB_DRIVER);
            
            // Établir la connexion
            String dbUrl = "jdbc:sqlite:" + DB_PATH.toString();
            connection = DriverManager.getConnection(dbUrl);
            
            // Initialiser la base de données
            initializeDatabase();
            
            LOGGER.info("Connexion à la base de données établie");
        } catch (ClassNotFoundException e) {
            LOGGER.severe("Driver SQLite non trouvé : " + e.getMessage());
            throw new SQLException("Driver non trouvé", e);
        } catch (IOException e) {
            LOGGER.severe("Erreur création dossier data : " + e.getMessage());
            throw new SQLException("Erreur création dossier", e);
        }
    }

    /**
     * Ferme la connexion à la base de données
     * Si la connexion est déjà fermée, aucune action n'est effectuée
     * 
     * @throws SQLException si la fermeture de la connexion échoue
     */
    public static void closeConnection() throws SQLException {
        if (connection != null) {
            try {
                connection.close();
                LOGGER.info("Connexion à la base de données fermée");
            } catch (SQLException e) {
                LOGGER.severe("Erreur fermeture connexion : " + e.getMessage());
            }
        }
    }

    /**
     * Récupère la connexion active
     * Si la connexion est fermée, elle est rétablie
     * 
     * @return la connexion à la base de données
     * @throws SQLException si la connexion n'est pas établie
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            initConnection();
        }
        return connection;
    }

    /**
     * Exécute une opération dans une transaction
     * 
     * @param operation l'opération à exécuter
     * @throws SQLException si l'opération échoue
     */
    public static void executeInTransaction(SqlOperation operation) throws SQLException {
        Connection conn = getConnection();
        boolean autoCommit = conn.getAutoCommit();
        try {
            conn.setAutoCommit(false);
            operation.execute(conn);
            conn.commit();
        } catch (SQLException e) {
            LOGGER.severe("Erreur durant la transaction : " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    LOGGER.severe("Erreur durant le rollback : " + ex.getMessage());
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(autoCommit);
                } catch (SQLException e) {
                    LOGGER.severe("Erreur restauration autoCommit : " + e.getMessage());
                }
            }
        }
    }

    /**
     * Interface fonctionnelle pour exécuter une opération SQL
     */
    @FunctionalInterface
    public interface SqlOperation {
        void execute(Connection conn) throws SQLException;
    }
}