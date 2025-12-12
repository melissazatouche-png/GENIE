package cabinetavocat10.dao;

import cabinetavocat10.beans.Dossier;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Dossierdao {
    
    // 1. Créer la table Dossier si elle n'existe pas
    public void creerTableDossier() {
        String sql = "CREATE TABLE IF NOT EXISTS Dossier (" +
                    "idDossier INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "reference TEXT UNIQUE NOT NULL, " +
                    "typeDossier TEXT, " +
                    "titre TEXT NOT NULL, " +
                    "description TEXT, " +
                    "dateOuverture TEXT, " +
                    "dateCloture TEXT, " +
                    "statut TEXT DEFAULT 'Nouveau', " +
                    "tribunal TEXT, " +
                    "juge TEXT, " +
                    "adversaire TEXT, " +
                    "fraisEstimes REAL DEFAULT 0.0, " +
                    "idClient INTEGER, " +
                    "idAvocat INTEGER)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Table 'Dossier' créée/vérifiée");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur création table Dossier: " + e.getMessage());
        }
    }
    
    // 2. Ajouter un dossier
    public boolean ajouterDossier(Dossier dossier) {
        creerTableDossier();
        
        String sql = "INSERT INTO Dossier (reference, typeDossier, titre, description, dateOuverture, " +
                     "dateCloture, statut, tribunal, juge, adversaire, fraisEstimes, idClient, idAvocat) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, dossier.getReference());
            pstmt.setString(2, dossier.getTypeDossier());
            pstmt.setString(3, dossier.getTitre());
            pstmt.setString(4, dossier.getDescription());
            pstmt.setString(5, dossier.getDateOuverture().toString());
            
            if (dossier.getDateCloture() != null) {
                pstmt.setString(6, dossier.getDateCloture().toString());
            } else {
                pstmt.setNull(6, Types.VARCHAR);
            }
            
            pstmt.setString(7, dossier.getStatut());
            pstmt.setString(8, dossier.getTribunal());
            pstmt.setString(9, dossier.getJuge());
            pstmt.setString(10, dossier.getAdversaire());
            pstmt.setDouble(11, dossier.getFraisEstimes());
            pstmt.setInt(12, dossier.getIdClient());
            pstmt.setInt(13, dossier.getIdAvocat());
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Dossier ajouté : " + dossier.getReference());
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur ajout dossier: " + e.getMessage());
            return false;
        }
    }
    
    // 3. Récupérer tous les dossiers
    public List<Dossier> getAllDossiers() {
        List<Dossier> dossiers = new ArrayList<>();
        creerTableDossier();
        
        String sql = "SELECT * FROM Dossier ORDER BY dateOuverture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Dossier dossier = mapResultSetToDossier(rs);
                dossiers.add(dossier);
            }
            
            System.out.println("✅ " + dossiers.size() + " dossiers récupérés");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur récupération dossiers: " + e.getMessage());
        }
        return dossiers;
    }
    
    // 4. Récupérer un dossier par ID
    public Dossier getDossierById(int idDossier) {
        creerTableDossier();
        String sql = "SELECT * FROM Dossier WHERE idDossier = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idDossier);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToDossier(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche dossier par ID: " + e.getMessage());
        }
        return null;
    }
    
    // 5. Récupérer dossiers par référence
    public Dossier getDossierByReference(String reference) {
        creerTableDossier();
        String sql = "SELECT * FROM Dossier WHERE reference = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, reference);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToDossier(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche par référence: " + e.getMessage());
        }
        return null;
    }
    
    // 6. Récupérer dossiers d'un client
    public List<Dossier> getDossiersParClient(int idClient) {
        List<Dossier> dossiers = new ArrayList<>();
        creerTableDossier();
        
        String sql = "SELECT * FROM Dossier WHERE idClient = ? ORDER BY dateOuverture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClient);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Dossier dossier = mapResultSetToDossier(rs);
                dossiers.add(dossier);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur dossiers par client: " + e.getMessage());
        }
        return dossiers;
    }
    
    // 7. Récupérer dossiers d'un avocat
    public List<Dossier> getDossiersParAvocat(int idAvocat) {
        List<Dossier> dossiers = new ArrayList<>();
        creerTableDossier();
        
        String sql = "SELECT * FROM Dossier WHERE idAvocat = ? ORDER BY dateOuverture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAvocat);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Dossier dossier = mapResultSetToDossier(rs);
                dossiers.add(dossier);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur dossiers par avocat: " + e.getMessage());
        }
        return dossiers;
    }
    
    // 8. Modifier un dossier
    public boolean modifierDossier(Dossier dossier) {
        creerTableDossier();
        
        String sql = "UPDATE Dossier SET reference = ?, typeDossier = ?, titre = ?, description = ?, " +
                     "dateOuverture = ?, dateCloture = ?, statut = ?, tribunal = ?, juge = ?, " +
                     "adversaire = ?, fraisEstimes = ?, idClient = ?, idAvocat = ? " +
                     "WHERE idDossier = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, dossier.getReference());
            pstmt.setString(2, dossier.getTypeDossier());
            pstmt.setString(3, dossier.getTitre());
            pstmt.setString(4, dossier.getDescription());
            pstmt.setString(5, dossier.getDateOuverture().toString());
            
            if (dossier.getDateCloture() != null) {
                pstmt.setString(6, dossier.getDateCloture().toString());
            } else {
                pstmt.setNull(6, Types.VARCHAR);
            }
            
            pstmt.setString(7, dossier.getStatut());
            pstmt.setString(8, dossier.getTribunal());
            pstmt.setString(9, dossier.getJuge());
            pstmt.setString(10, dossier.getAdversaire());
            pstmt.setDouble(11, dossier.getFraisEstimes());
            pstmt.setInt(12, dossier.getIdClient());
            pstmt.setInt(13, dossier.getIdAvocat());
            pstmt.setInt(14, dossier.getIdDossier());
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Dossier modifié : " + dossier.getReference());
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur modification dossier: " + e.getMessage());
            return false;
        }
    }
    
    // 9. Modifier seulement le statut d'un dossier
    public boolean modifierStatutDossier(int idDossier, String nouveauStatut) {
        creerTableDossier();
        
        String sql = "UPDATE Dossier SET statut = ? WHERE idDossier = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nouveauStatut);
            pstmt.setInt(2, idDossier);
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Statut dossier " + idDossier + " modifié en: " + nouveauStatut);
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur modification statut: " + e.getMessage());
            return false;
        }
    }
    
    // 10. Clôturer un dossier
    public boolean cloturerDossier(int idDossier) {
        creerTableDossier();
        
        String sql = "UPDATE Dossier SET statut = 'Clôturé', dateCloture = ? WHERE idDossier = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, new java.util.Date().toString());
            pstmt.setInt(2, idDossier);
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Dossier " + idDossier + " clôturé");
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur clôture dossier: " + e.getMessage());
            return false;
        }
    }
    
    // 11. Rechercher des dossiers
    public List<Dossier> rechercherDossiers(String motCle) {
        List<Dossier> dossiers = new ArrayList<>();
        creerTableDossier();
        
        String sql = "SELECT * FROM Dossier WHERE " +
                     "reference LIKE ? OR " +
                     "titre LIKE ? OR " +
                     "typeDossier LIKE ? OR " +
                     "statut LIKE ? OR " +
                     "tribunal LIKE ? OR " +
                     "adversaire LIKE ? " +
                     "ORDER BY dateOuverture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String recherche = "%" + motCle + "%";
            pstmt.setString(1, recherche);
            pstmt.setString(2, recherche);
            pstmt.setString(3, recherche);
            pstmt.setString(4, recherche);
            pstmt.setString(5, recherche);
            pstmt.setString(6, recherche);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Dossier dossier = mapResultSetToDossier(rs);
                dossiers.add(dossier);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche dossiers: " + e.getMessage());
        }
        return dossiers;
    }
    
    // 12. Supprimer un dossier (MÉTHODE AJOUTÉE)
    public boolean supprimerDossier(int idDossier) {
        creerTableDossier();
        String sql = "DELETE FROM Dossier WHERE idDossier = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idDossier);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Dossier " + idDossier + " supprimé");
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur suppression dossier: " + e.getMessage());
            return false;
        }
    }
    
    // 13. Compter les dossiers par statut
    public int countDossiersParStatut(String statut) {
        creerTableDossier();
        String sql = "SELECT COUNT(*) as total FROM Dossier WHERE statut = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, statut);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur comptage dossiers: " + e.getMessage());
        }
        return 0;
    }
    
    // 14. Vérifier si référence existe
    public boolean referenceExiste(String reference) {
        creerTableDossier();
        String sql = "SELECT COUNT(*) as count FROM Dossier WHERE reference = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, reference);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur vérification référence: " + e.getMessage());
        }
        return false;
    }
    
    // 15. Méthode pour obtenir les statistiques générales
    public java.util.Map<String, Integer> getStatistiques() {
        java.util.Map<String, Integer> stats = new java.util.HashMap<>();
        creerTableDossier();
        
        String sql = "SELECT statut, COUNT(*) as count FROM Dossier GROUP BY statut";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                stats.put(rs.getString("statut"), rs.getInt("count"));
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur statistiques: " + e.getMessage());
        }
        
        return stats;
    }
    
    // Méthode utilitaire pour mapper ResultSet à Dossier
    private Dossier mapResultSetToDossier(ResultSet rs) throws SQLException {
        Dossier dossier = new Dossier();
        dossier.setIdDossier(rs.getInt("idDossier"));
        dossier.setReference(rs.getString("reference"));
        dossier.setTypeDossier(rs.getString("typeDossier"));
        dossier.setTitre(rs.getString("titre"));
        dossier.setDescription(rs.getString("description"));
        
        // Gestion des dates
        try {
            String dateOuvertureStr = rs.getString("dateOuverture");
            if (dateOuvertureStr != null) {
                dossier.setDateOuverture(new java.util.Date(dateOuvertureStr));
            }
            
            String dateClotureStr = rs.getString("dateCloture");
            if (dateClotureStr != null && !dateClotureStr.isEmpty()) {
                dossier.setDateCloture(new java.util.Date(dateClotureStr));
            }
        } catch (Exception e) {
            dossier.setDateOuverture(new java.util.Date());
        }
        
        dossier.setStatut(rs.getString("statut"));
        dossier.setTribunal(rs.getString("tribunal"));
        dossier.setJuge(rs.getString("juge"));
        dossier.setAdversaire(rs.getString("adversaire"));
        dossier.setFraisEstimes(rs.getDouble("fraisEstimes"));
        dossier.setIdClient(rs.getInt("idClient"));
        dossier.setIdAvocat(rs.getInt("idAvocat"));
        
        return dossier;
    }
    
    // 16. Méthode de test
    public void testerDAO() {
        System.out.println("\n=== TEST DOSSIER DAO ===");
        
        // Tester la connexion
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connexion OK");
        } else {
            System.out.println("❌ Connexion échouée");
            return;
        }
        
        // Créer table
        System.out.println("\n1. Création table Dossier...");
        creerTableDossier();
        
        // Ajouter un dossier test
        System.out.println("\n2. Ajout d'un dossier test...");
        Dossier testDossier = new Dossier("DOS-2025-001", "Droit civil", "Divorce Durand", 1, 1);
        testDossier.setDescription("Procédure de divorce avec partage des biens");
        testDossier.setTribunal("Tribunal d'Alger");
        testDossier.setAdversaire("M. Pierre Durand");
        testDossier.setFraisEstimes(2500.00);
        
        boolean ajoute = ajouterDossier(testDossier);
        System.out.println("   Résultat: " + (ajoute ? "✅ Réussi" : "❌ Échec"));
        
        // Lister les dossiers
        System.out.println("\n3. Liste des dossiers...");
        List<Dossier> dossiers = getAllDossiers();
        
        if (dossiers.isEmpty()) {
            System.out.println("   Aucun dossier trouvé");
        } else {
            for (Dossier dossier : dossiers) {
                System.out.println("   - " + dossier.getReference() + 
                                 " : " + dossier.getTitre() + 
                                 " (" + dossier.getStatut() + ")");
            }
        }
        
        // Compter par statut
        System.out.println("\n4. Statistiques...");
        int nouveaux = countDossiersParStatut("Nouveau");
        System.out.println("   Dossiers 'Nouveau': " + nouveaux);
        
        System.out.println("\n=== FIN TEST ===");
    }
    
    // Main pour tester
    public static void main(String[] args) {
        Dossierdao dao = new Dossierdao();
        dao.testerDAO();
    }
}