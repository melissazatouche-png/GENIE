package cabinetavocat10.dao;

import cabinetavocat10.beans.RendezVous;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RendezVousdao {
    
    // 1. Créer la table RendezVous si elle n'existe pas
    public void creerTableRendezVous() {
        String sql = "CREATE TABLE IF NOT EXISTS RendezVous (" +
                    "idRdv INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "dateHeure TEXT NOT NULL, " +
                    "typeRdv TEXT DEFAULT 'Consultation', " +
                    "lieu TEXT DEFAULT 'Cabinet', " +
                    "objet TEXT NOT NULL, " +
                    "notes TEXT, " +
                    "statut TEXT DEFAULT 'Planifié', " +
                    "idClient INTEGER NOT NULL, " +
                    "idAvocat INTEGER NOT NULL, " +
                    "idDossier INTEGER)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Table 'RendezVous' créée/vérifiée");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur création table RendezVous: " + e.getMessage());
        }
    }
    
    // 2. Ajouter un rendez-vous
    public boolean ajouterRendezVous(RendezVous rdv) {
        // Assurer que la table existe
        creerTableRendezVous();
        
        String sql = "INSERT INTO RendezVous (dateHeure, typeRdv, lieu, objet, notes, statut, idClient, idAvocat, idDossier) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, rdv.getDateHeure().toString());
            pstmt.setString(2, rdv.getTypeRdv());
            pstmt.setString(3, rdv.getLieu() != null ? rdv.getLieu() : "Cabinet");
            pstmt.setString(4, rdv.getObjet());
            pstmt.setString(5, rdv.getNotes());
            pstmt.setString(6, rdv.getStatut());
            pstmt.setInt(7, rdv.getIdClient());
            pstmt.setInt(8, rdv.getIdAvocat());
            
            if (rdv.getIdDossier() > 0) {
                pstmt.setInt(9, rdv.getIdDossier());
            } else {
                pstmt.setNull(9, Types.INTEGER);
            }
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Rendez-vous ajouté : " + rdv.getObjet());
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur ajout rendez-vous: " + e.getMessage());
            return false;
        }
    }
    
    // 3. Récupérer tous les rendez-vous
    public List<RendezVous> getAllRendezVous() {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous ORDER BY dateHeure DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
            System.out.println("✅ " + rendezVousList.size() + " rendez-vous récupérés");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur récupération rendez-vous: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 4. Récupérer un rendez-vous par ID
    public RendezVous getRendezVousById(int idRdv) {
        creerTableRendezVous();
        String sql = "SELECT * FROM RendezVous WHERE idRdv = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idRdv);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToRendezVous(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche rendez-vous par ID: " + e.getMessage());
        }
        return null;
    }
    
    // 5. Récupérer les rendez-vous d'un client
    public List<RendezVous> getRendezVousParClient(int idClient) {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous WHERE idClient = ? ORDER BY dateHeure DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClient);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur rendez-vous par client: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 6. Récupérer les rendez-vous d'un avocat
    public List<RendezVous> getRendezVousParAvocat(int idAvocat) {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous WHERE idAvocat = ? ORDER BY dateHeure";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAvocat);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur rendez-vous par avocat: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 7. Récupérer les rendez-vous d'un dossier
    public List<RendezVous> getRendezVousParDossier(int idDossier) {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous WHERE idDossier = ? ORDER BY dateHeure";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idDossier);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur rendez-vous par dossier: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 8. Récupérer les rendez-vous pour une date spécifique
    public List<RendezVous> getRendezVousParDate(Date date) {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous WHERE date(dateHeure) = date(?) ORDER BY dateHeure";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, date.toString());
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur rendez-vous par date: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 9. Récupérer les rendez-vous à venir
    public List<RendezVous> getRendezVousAVenir() {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous WHERE dateHeure >= datetime('now') AND statut = 'Planifié' ORDER BY dateHeure";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur rendez-vous à venir: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 10. Récupérer les rendez-vous du jour
    public List<RendezVous> getRendezVousDuJour() {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous WHERE date(dateHeure) = date('now') ORDER BY dateHeure";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur rendez-vous du jour: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 11. Modifier un rendez-vous
    public boolean modifierRendezVous(RendezVous rdv) {
        creerTableRendezVous();
        
        String sql = "UPDATE RendezVous SET dateHeure = ?, typeRdv = ?, lieu = ?, objet = ?, " +
                     "notes = ?, statut = ?, idClient = ?, idAvocat = ?, idDossier = ? " +
                     "WHERE idRdv = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, rdv.getDateHeure().toString());
            pstmt.setString(2, rdv.getTypeRdv());
            pstmt.setString(3, rdv.getLieu());
            pstmt.setString(4, rdv.getObjet());
            pstmt.setString(5, rdv.getNotes());
            pstmt.setString(6, rdv.getStatut());
            pstmt.setInt(7, rdv.getIdClient());
            pstmt.setInt(8, rdv.getIdAvocat());
            
            if (rdv.getIdDossier() > 0) {
                pstmt.setInt(9, rdv.getIdDossier());
            } else {
                pstmt.setNull(9, Types.INTEGER);
            }
            
            pstmt.setInt(10, rdv.getIdRdv());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur modification rendez-vous: " + e.getMessage());
            return false;
        }
    }
    
    // 12. Modifier le statut d'un rendez-vous
    public boolean modifierStatutRendezVous(int idRdv, String nouveauStatut) {
        creerTableRendezVous();
        
        String sql = "UPDATE RendezVous SET statut = ? WHERE idRdv = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nouveauStatut);
            pstmt.setInt(2, idRdv);
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur modification statut: " + e.getMessage());
            return false;
        }
    }
    
    // 13. Confirmer un rendez-vous
    public boolean confirmerRendezVous(int idRdv) {
        return modifierStatutRendezVous(idRdv, "Confirmé");
    }
    
    // 14. Annuler un rendez-vous
    public boolean annulerRendezVous(int idRdv) {
        return modifierStatutRendezVous(idRdv, "Annulé");
    }
    
    // 15. Terminer un rendez-vous
    public boolean terminerRendezVous(int idRdv) {
        return modifierStatutRendezVous(idRdv, "Terminé");
    }
    
    // 16. Supprimer un rendez-vous
    public boolean supprimerRendezVous(int idRdv) {
        creerTableRendezVous();
        String sql = "DELETE FROM RendezVous WHERE idRdv = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idRdv);
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur suppression rendez-vous: " + e.getMessage());
            return false;
        }
    }
    
    // 17. Rechercher des rendez-vous
    public List<RendezVous> rechercherRendezVous(String motCle) {
        List<RendezVous> rendezVousList = new ArrayList<>();
        creerTableRendezVous();
        
        String sql = "SELECT * FROM RendezVous WHERE " +
                     "objet LIKE ? OR " +
                     "typeRdv LIKE ? OR " +
                     "lieu LIKE ? OR " +
                     "notes LIKE ? OR " +
                     "statut LIKE ? " +
                     "ORDER BY dateHeure DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String recherche = "%" + motCle + "%";
            pstmt.setString(1, recherche);
            pstmt.setString(2, recherche);
            pstmt.setString(3, recherche);
            pstmt.setString(4, recherche);
            pstmt.setString(5, recherche);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                RendezVous rdv = mapResultSetToRendezVous(rs);
                rendezVousList.add(rdv);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche rendez-vous: " + e.getMessage());
        }
        return rendezVousList;
    }
    
    // 18. Compter les rendez-vous par statut
    public int countRendezVousParStatut(String statut) {
        creerTableRendezVous();
        String sql = "SELECT COUNT(*) as total FROM RendezVous WHERE statut = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, statut);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur comptage rendez-vous: " + e.getMessage());
        }
        return 0;
    }
    
    // 19. Vérifier les conflits d'horaire pour un avocat
    public boolean verifierConflitHoraire(int idAvocat, Date dateHeure) {
        creerTableRendezVous();
        
        // Vérifier s'il y a un rendez-vous dans les 2 heures avant ou après
        String sql = "SELECT COUNT(*) as count FROM RendezVous " +
                    "WHERE idAvocat = ? AND statut = 'Planifié' " +
                    "AND abs(strftime('%s', dateHeure) - strftime('%s', ?)) < 7200"; // 2 heures = 7200 secondes
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAvocat);
            pstmt.setString(2, dateHeure.toString());
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur vérification conflit: " + e.getMessage());
        }
        return false;
    }
    
    // Méthode utilitaire pour mapper ResultSet à RendezVous
    private RendezVous mapResultSetToRendezVous(ResultSet rs) throws SQLException {
        RendezVous rdv = new RendezVous();
        rdv.setIdRdv(rs.getInt("idRdv"));
        
        // Gestion de la date
        try {
            String dateStr = rs.getString("dateHeure");
            if (dateStr != null) {
                // Essayer de parser la date
                rdv.setDateHeure(new Date(java.sql.Timestamp.valueOf(dateStr).getTime()));
            }
        } catch (Exception e) {
            rdv.setDateHeure(new Date());
        }
        
        rdv.setTypeRdv(rs.getString("typeRdv"));
        rdv.setLieu(rs.getString("lieu"));
        rdv.setObjet(rs.getString("objet"));
        rdv.setNotes(rs.getString("notes"));
        rdv.setStatut(rs.getString("statut"));
        rdv.setIdClient(rs.getInt("idClient"));
        rdv.setIdAvocat(rs.getInt("idAvocat"));
        rdv.setIdDossier(rs.getInt("idDossier"));
        
        return rdv;
    }
    
    // 20. Méthode de test
    public void testerDAO() {
        System.out.println("\n=== TEST RENDEZ-VOUS DAO ===");
        
        // Tester la connexion
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connexion OK");
        } else {
            System.out.println("❌ Connexion échouée");
            return;
        }
        
        // Créer table
        System.out.println("\n1. Création table RendezVous...");
        creerTableRendezVous();
        
        // Ajouter un rendez-vous test
        System.out.println("\n2. Ajout d'un rendez-vous test...");
        RendezVous testRdv = new RendezVous(
            new Date(System.currentTimeMillis() + 86400000), // Demain
            "Consultation", 
            "Première consultation divorce", 
            1, 1
        );
        testRdv.setLieu("Cabinet");
        testRdv.setNotes("Apporter tous les documents");
        
        boolean ajoute = ajouterRendezVous(testRdv);
        System.out.println("   Résultat: " + (ajoute ? "✅ Réussi" : "❌ Échec"));
        
        // Ajouter un autre rendez-vous
        RendezVous testRdv2 = new RendezVous(
            new Date(System.currentTimeMillis() + 172800000), // Après-demain
            "Audience", 
            "Audience préliminaire", 
            2, 1
        );
        testRdv2.setLieu("Tribunal d'Alger");
        ajouterRendezVous(testRdv2);
        
        // Lister les rendez-vous
        System.out.println("\n3. Liste des rendez-vous...");
        List<RendezVous> rendezVousList = getAllRendezVous();
        
        if (rendezVousList.isEmpty()) {
            System.out.println("   Aucun rendez-vous trouvé");
        } else {
            for (RendezVous rdv : rendezVousList) {
                System.out.println("   - " + rdv.getDateHeure() + 
                                 " : " + rdv.getObjet() + 
                                 " (" + rdv.getStatut() + ")");
            }
        }
        
        // Rendez-vous à venir
        System.out.println("\n4. Rendez-vous à venir...");
        List<RendezVous> aVenir = getRendezVousAVenir();
        System.out.println("   Nombre: " + aVenir.size());
        
        // Compter par statut
        System.out.println("\n5. Statistiques...");
        int planifies = countRendezVousParStatut("Planifié");
        int confirmes = countRendezVousParStatut("Confirmé");
        System.out.println("   Planifiés: " + planifies);
        System.out.println("   Confirmés: " + confirmes);
        
        System.out.println("\n=== FIN TEST ===");
    }
    
    // Main pour tester
    public static void main(String[] args) {
        RendezVousdao dao = new RendezVousdao();
        dao.testerDAO();
    }
}