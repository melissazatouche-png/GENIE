package cabinetavocat10.dao;

import cabinetavocat10.beans.Avocat;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Avocatdao {
    
    // 1. Créer la table Avocat si elle n'existe pas
    public void creerTableAvocat() {
        String sql = "CREATE TABLE IF NOT EXISTS Avocat (" +
                    "idAvocat INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "matricule TEXT UNIQUE NOT NULL, " +
                    "nom TEXT NOT NULL, " +
                    "prenom TEXT NOT NULL, " +
                    "specialite TEXT, " +
                    "telephone TEXT, " +
                    "email TEXT, " +
                    "bureau TEXT, " +
                    "dateEmbauche TEXT, " +  // SQLite stocke les dates en TEXT
                    "tauxHoraire REAL, " +    // REAL pour les décimales
                    "actif INTEGER)";         // INTEGER pour boolean (0=false, 1=true)
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Table 'Avocat' créée/vérifiée");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur création table Avocat: " + e.getMessage());
        }
    }
    
    // 2. Ajouter un avocat
    public boolean ajouterAvocat(Avocat avocat) {
        // D'abord, assurez-vous que la table existe
        creerTableAvocat();
        
        String sql = "INSERT INTO Avocat (matricule, nom, prenom, specialite, telephone, email, bureau, dateEmbauche, tauxHoraire, actif) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, avocat.getMatricule());
            pstmt.setString(2, avocat.getNom());
            pstmt.setString(3, avocat.getPrenom());
            pstmt.setString(4, avocat.getSpecialite());
            pstmt.setString(5, avocat.getTelephone());
            pstmt.setString(6, avocat.getEmail());
            pstmt.setString(7, avocat.getBureau());
            pstmt.setString(8, avocat.getDateEmbauche().toString()); // Date en TEXT
            pstmt.setDouble(9, avocat.getTauxHoraire());
            pstmt.setInt(10, avocat.isActif() ? 1 : 0); // Boolean -> 1 ou 0
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Avocat ajouté : " + avocat.getNomComplet());
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur ajout avocat: " + e.getMessage());
            return false;
        }
    }
    
    // 3. Récupérer tous les avocats
    public List<Avocat> getAllAvocats() {
        List<Avocat> avocats = new ArrayList<>();
        
        // D'abord, assurez-vous que la table existe
        creerTableAvocat();
        
        String sql = "SELECT * FROM Avocat ORDER BY nom, prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Avocat avocat = new Avocat();
                avocat.setIdAvocat(rs.getInt("idAvocat"));
                avocat.setMatricule(rs.getString("matricule"));
                avocat.setNom(rs.getString("nom"));
                avocat.setPrenom(rs.getString("prenom"));
                avocat.setSpecialite(rs.getString("specialite"));
                avocat.setTelephone(rs.getString("telephone"));
                avocat.setEmail(rs.getString("email"));
                avocat.setBureau(rs.getString("bureau"));
                
                // Pour la date (stockée en TEXT dans SQLite)
                String dateStr = rs.getString("dateEmbauche");
                if (dateStr != null) {
                    try {
                        avocat.setDateEmbauche(java.sql.Date.valueOf(dateStr));
                    } catch (Exception e) {
                        // Si format différent
                        avocat.setDateEmbauche(new java.util.Date());
                    }
                }
                
                avocat.setTauxHoraire(rs.getDouble("tauxHoraire"));
                avocat.setActif(rs.getInt("actif") == 1); // 1 -> true, 0 -> false
                
                avocats.add(avocat);
            }
            
            System.out.println("✅ " + avocats.size() + " avocats récupérés");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur récupération avocats: " + e.getMessage());
        }
        return avocats;
    }
    
    // 4. Méthode de test simple
    public void testerDAO() {
        System.out.println("\n=== TEST AVOCAT DAO ===");
        
        // Tester la connexion
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connexion OK");
        } else {
            System.out.println("❌ Connexion échouée");
            return;
        }
        
        // Ajouter un avocat de test
        System.out.println("\n1. Ajout d'un avocat test...");
        Avocat testAvocat = new Avocat("AV-001", "Dupont", "Jean", "Droit des affaires");
        testAvocat.setTelephone("0555123456");
        testAvocat.setEmail("jean.dupont@cabinet.com");
        testAvocat.setBureau("Bureau A1");
        testAvocat.setTauxHoraire(200.00);
        
        boolean ajoute = ajouterAvocat(testAvocat);
        System.out.println("   Résultat: " + (ajoute ? "✅ Réussi" : "❌ Échec"));
        
        // Lister les avocats
        System.out.println("\n2. Liste des avocats...");
        List<Avocat> avocats = getAllAvocats();
        
        if (avocats.isEmpty()) {
            System.out.println("   Aucun avocat trouvé");
        } else {
            for (Avocat avocat : avocats) {
                System.out.println("   - " + avocat.getNomComplet() + 
                                 " (" + avocat.getSpecialite() + ")");
            }
        }
        
        System.out.println("\n=== FIN TEST ===");
    }
    
    // Main pour tester
    public static void main(String[] args) {
        Avocatdao dao = new Avocatdao();
        dao.testerDAO();
    }
}