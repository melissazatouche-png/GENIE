package cabinetavocat10.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Chemin vers le fichier de base de données SQLite
    private static final String URL = "jdbc:sqlite:cabinet_avocat.db";
    private static Connection connection = null;
    
    // Méthode pour obtenir la connexion (IMPORTANT : doit être STATIC)
    public static Connection getConnection() {
        try {
            // Si la connexion n'existe pas ou est fermée
            if (connection == null || connection.isClosed()) {
                // Charger le driver SQLite
                Class.forName("org.sqlite.JDBC");
                // Établir la connexion
                connection = DriverManager.getConnection(URL);
                System.out.println("✅ Connexion SQLite établie : cabinet_avocat.db");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("❌ ERREUR : Driver SQLite introuvable !");
            System.err.println("Ajoutez sqlite-jdbc-3.45.1.0.jar aux bibliothèques du projet");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ ERREUR : Impossible de se connecter à SQLite !");
            e.printStackTrace();
        }
        return connection;
    }
    
    // Méthode pour fermer la connexion
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Connexion SQLite fermée.");
            }
        } catch (SQLException e) {
            System.err.println("Erreur fermeture connexion.");
        }
    }
    
    // Méthode de test
    public static void testConnection() {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("✅ Test connexion SQLite : RÉUSSI");
            try {
                conn.close();
            } catch (SQLException e) {
                // Ignorer
            }
        } else {
            System.out.println("❌ Test connexion SQLite : ÉCHEC");
        }
    }
    
    // MAIN pour tester (gardez-le pour le moment)
    public static void main(String[] args) {
        System.out.println("=== TEST DATABASECONNECTION ===");
        testConnection();
    }
}