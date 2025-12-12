package cabinetavocat10.dao;

import cabinetavocat10.beans.Utilisateur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Utilisateurdao {
    
    // 1. Créer la table Utilisateur si elle n'existe pas
    public void creerTableUtilisateur() {
        String sql = "CREATE TABLE IF NOT EXISTS Utilisateur (" +
                    "idUtilisateur INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT UNIQUE NOT NULL, " +
                    "password TEXT NOT NULL, " +
                    "nom TEXT NOT NULL, " +
                    "prenom TEXT NOT NULL, " +
                    "role TEXT DEFAULT 'utilisateur', " +
                    "actif INTEGER DEFAULT 1)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Table 'Utilisateur' créée/vérifiée");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur création table Utilisateur: " + e.getMessage());
        }
    }
    
    // 2. Ajouter un utilisateur
    public boolean ajouterUtilisateur(Utilisateur utilisateur) {
        // Assurer que la table existe
        creerTableUtilisateur();
        
        String sql = "INSERT INTO Utilisateur (username, password, nom, prenom, role, actif) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, utilisateur.getUsername());
            pstmt.setString(2, utilisateur.getPassword());
            pstmt.setString(3, utilisateur.getNom());
            pstmt.setString(4, utilisateur.getPrenom());
            pstmt.setString(5, utilisateur.getRole());
            pstmt.setInt(6, utilisateur.isActif() ? 1 : 0);
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Utilisateur ajouté : " + utilisateur.getUsername());
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur ajout utilisateur: " + e.getMessage());
            return false;
        }
    }
    
    // 3. Vérifier les identifiants de connexion
    public Utilisateur verifierLogin(String username, String password) {
        creerTableUtilisateur();
        
        String sql = "SELECT * FROM Utilisateur WHERE username = ? AND password = ? AND actif = 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToUtilisateur(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur vérification login: " + e.getMessage());
        }
        return null;
    }
    
    // 4. Récupérer tous les utilisateurs
    public List<Utilisateur> getAllUtilisateurs() {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        creerTableUtilisateur();
        
        String sql = "SELECT * FROM Utilisateur ORDER BY nom, prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Utilisateur utilisateur = mapResultSetToUtilisateur(rs);
                utilisateurs.add(utilisateur);
            }
            
            System.out.println("✅ " + utilisateurs.size() + " utilisateurs récupérés");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur récupération utilisateurs: " + e.getMessage());
        }
        return utilisateurs;
    }
    
    // 5. Récupérer un utilisateur par ID
    public Utilisateur getUtilisateurById(int idUtilisateur) {
        creerTableUtilisateur();
        String sql = "SELECT * FROM Utilisateur WHERE idUtilisateur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idUtilisateur);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToUtilisateur(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche utilisateur par ID: " + e.getMessage());
        }
        return null;
    }
    
    // 6. Récupérer un utilisateur par username
    public Utilisateur getUtilisateurByUsername(String username) {
        creerTableUtilisateur();
        String sql = "SELECT * FROM Utilisateur WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToUtilisateur(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche par username: " + e.getMessage());
        }
        return null;
    }
    
    // 7. Modifier un utilisateur
    public boolean modifierUtilisateur(Utilisateur utilisateur) {
        creerTableUtilisateur();
        
        String sql = "UPDATE Utilisateur SET username = ?, nom = ?, prenom = ?, role = ?, actif = ? " +
                     "WHERE idUtilisateur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, utilisateur.getUsername());
            pstmt.setString(2, utilisateur.getNom());
            pstmt.setString(3, utilisateur.getPrenom());
            pstmt.setString(4, utilisateur.getRole());
            pstmt.setInt(5, utilisateur.isActif() ? 1 : 0);
            pstmt.setInt(6, utilisateur.getIdUtilisateur());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur modification utilisateur: " + e.getMessage());
            return false;
        }
    }
    
    // 8. Changer le mot de passe
    public boolean changerMotDePasse(int idUtilisateur, String nouveauPassword) {
        creerTableUtilisateur();
        
        String sql = "UPDATE Utilisateur SET password = ? WHERE idUtilisateur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nouveauPassword);
            pstmt.setInt(2, idUtilisateur);
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur changement mot de passe: " + e.getMessage());
            return false;
        }
    }
    
    // 9. Activer un utilisateur
    public boolean activerUtilisateur(int idUtilisateur) {
        creerTableUtilisateur();
        
        String sql = "UPDATE Utilisateur SET actif = 1 WHERE idUtilisateur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idUtilisateur);
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur activation utilisateur: " + e.getMessage());
            return false;
        }
    }
    
    // 10. Désactiver un utilisateur
    public boolean desactiverUtilisateur(int idUtilisateur) {
        creerTableUtilisateur();
        
        String sql = "UPDATE Utilisateur SET actif = 0 WHERE idUtilisateur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idUtilisateur);
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur désactivation utilisateur: " + e.getMessage());
            return false;
        }
    }
    
    // 11. Supprimer un utilisateur
    public boolean supprimerUtilisateur(int idUtilisateur) {
        creerTableUtilisateur();
        String sql = "DELETE FROM Utilisateur WHERE idUtilisateur = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idUtilisateur);
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur suppression utilisateur: " + e.getMessage());
            return false;
        }
    }
    
    // 12. Rechercher des utilisateurs
    public List<Utilisateur> rechercherUtilisateurs(String motCle) {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        creerTableUtilisateur();
        
        String sql = "SELECT * FROM Utilisateur WHERE " +
                     "username LIKE ? OR " +
                     "nom LIKE ? OR " +
                     "prenom LIKE ? OR " +
                     "role LIKE ? " +
                     "ORDER BY nom, prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String recherche = "%" + motCle + "%";
            pstmt.setString(1, recherche);
            pstmt.setString(2, recherche);
            pstmt.setString(3, recherche);
            pstmt.setString(4, recherche);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Utilisateur utilisateur = mapResultSetToUtilisateur(rs);
                utilisateurs.add(utilisateur);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche utilisateurs: " + e.getMessage());
        }
        return utilisateurs;
    }
    
    // 13. Récupérer les utilisateurs par rôle
    public List<Utilisateur> getUtilisateursParRole(String role) {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        creerTableUtilisateur();
        
        String sql = "SELECT * FROM Utilisateur WHERE role = ? AND actif = 1 ORDER BY nom, prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, role);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Utilisateur utilisateur = mapResultSetToUtilisateur(rs);
                utilisateurs.add(utilisateur);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur utilisateurs par rôle: " + e.getMessage());
        }
        return utilisateurs;
    }
    
    // 14. Récupérer les utilisateurs actifs seulement
    public List<Utilisateur> getUtilisateursActifs() {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        creerTableUtilisateur();
        
        String sql = "SELECT * FROM Utilisateur WHERE actif = 1 ORDER BY nom, prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Utilisateur utilisateur = mapResultSetToUtilisateur(rs);
                utilisateurs.add(utilisateur);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur utilisateurs actifs: " + e.getMessage());
        }
        return utilisateurs;
    }
    
    // 15. Compter le nombre total d'utilisateurs
    public int countUtilisateurs() {
        creerTableUtilisateur();
        String sql = "SELECT COUNT(*) as total FROM Utilisateur";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur comptage utilisateurs: " + e.getMessage());
        }
        return 0;
    }
    
    // 16. Compter les utilisateurs par rôle
    public int countUtilisateursParRole(String role) {
        creerTableUtilisateur();
        String sql = "SELECT COUNT(*) as total FROM Utilisateur WHERE role = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, role);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur comptage par rôle: " + e.getMessage());
        }
        return 0;
    }
    
    // 17. Vérifier si username existe déjà
    public boolean usernameExiste(String username) {
        creerTableUtilisateur();
        String sql = "SELECT COUNT(*) as count FROM Utilisateur WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur vérification username: " + e.getMessage());
        }
        return false;
    }
    
    // 18. Initialiser les utilisateurs par défaut
    public void initialiserUtilisateursDefaut() {
        creerTableUtilisateur();
        
        // Vérifier si l'admin existe déjà
        if (!usernameExiste("admin")) {
            Utilisateur admin = new Utilisateur("admin", "admin123", "Administrateur", "Système", "admin");
            ajouterUtilisateur(admin);
            System.out.println("✅ Utilisateur admin créé");
        }
        
        if (!usernameExiste("secretariat")) {
            Utilisateur secretariat = new Utilisateur("secretariat", "secret123", "Secrétaire", "Cabinet", "secretariat");
            ajouterUtilisateur(secretariat);
            System.out.println("✅ Utilisateur secrétariat créé");
        }
        
        if (!usernameExiste("avocat")) {
            Utilisateur avocat = new Utilisateur("avocat", "avocat123", "Maître", "Avocat", "avocat");
            ajouterUtilisateur(avocat);
            System.out.println("✅ Utilisateur avocat créé");
        }
    }
    
    // Méthode utilitaire pour mapper ResultSet à Utilisateur
    private Utilisateur mapResultSetToUtilisateur(ResultSet rs) throws SQLException {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setIdUtilisateur(rs.getInt("idUtilisateur"));
        utilisateur.setUsername(rs.getString("username"));
        utilisateur.setPassword(rs.getString("password"));
        utilisateur.setNom(rs.getString("nom"));
        utilisateur.setPrenom(rs.getString("prenom"));
        utilisateur.setRole(rs.getString("role"));
        utilisateur.setActif(rs.getInt("actif") == 1);
        return utilisateur;
    }
    
    // 19. Méthode de test
    public void testerDAO() {
        System.out.println("\n=== TEST UTILISATEUR DAO ===");
        
        // Tester la connexion
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connexion OK");
        } else {
            System.out.println("❌ Connexion échouée");
            return;
        }
        
        // Créer table
        System.out.println("\n1. Création table Utilisateur...");
        creerTableUtilisateur();
        
        // Initialiser les utilisateurs par défaut
        System.out.println("\n2. Initialisation utilisateurs par défaut...");
        initialiserUtilisateursDefaut();
        
        // Tester la connexion
        System.out.println("\n3. Test connexion utilisateur...");
        Utilisateur userTest = verifierLogin("admin", "admin123");
        if (userTest != null) {
            System.out.println("   ✅ Connexion admin réussie : " + userTest.getNomComplet());
        } else {
            System.out.println("   ❌ Échec connexion admin");
        }
        
        // Ajouter un utilisateur test
        System.out.println("\n4. Ajout d'un utilisateur test...");
        Utilisateur testUtilisateur = new Utilisateur("test", "test123", "Test", "Utilisateur", "utilisateur");
        
        boolean ajoute = ajouterUtilisateur(testUtilisateur);
        System.out.println("   Résultat: " + (ajoute ? "✅ Réussi" : "❌ Échec"));
        
        // Lister les utilisateurs
        System.out.println("\n5. Liste des utilisateurs...");
        List<Utilisateur> utilisateurs = getAllUtilisateurs();
        
        if (utilisateurs.isEmpty()) {
            System.out.println("   Aucun utilisateur trouvé");
        } else {
            for (Utilisateur utilisateur : utilisateurs) {
                String statut = utilisateur.isActif() ? "Actif" : "Inactif";
                System.out.println("   - " + utilisateur.getUsername() + 
                                 " : " + utilisateur.getNomComplet() + 
                                 " (" + utilisateur.getRole() + " - " + statut + ")");
            }
        }
        
        // Statistiques
        System.out.println("\n6. Statistiques...");
        int total = countUtilisateurs();
        int admins = countUtilisateursParRole("admin");
        int secretariat = countUtilisateursParRole("secretariat");
        int avocats = countUtilisateursParRole("avocat");
        
        System.out.println("   Total utilisateurs: " + total);
        System.out.println("   Admins: " + admins);
        System.out.println("   Secrétariat: " + secretariat);
        System.out.println("   Avocats: " + avocats);
        
        System.out.println("\n=== FIN TEST ===");
    }
    
    // Main pour tester
    public static void main(String[] args) {
        Utilisateurdao dao = new Utilisateurdao();
        dao.testerDAO();
    }
}