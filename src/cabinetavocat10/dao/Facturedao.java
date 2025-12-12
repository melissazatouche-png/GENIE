package cabinetavocat10.dao;

import cabinetavocat10.beans.Facture;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Facturedao {
    
    // 1. Créer la table Facture si elle n'existe pas
    public void creerTableFacture() {
        String sql = "CREATE TABLE IF NOT EXISTS Facture (" +
                    "idFacture INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "numero TEXT UNIQUE NOT NULL, " +
                    "dateFacture TEXT NOT NULL, " +
                    "dateEcheance TEXT, " +
                    "description TEXT, " +
                    "montantHT REAL DEFAULT 0.0, " +
                    "tva REAL DEFAULT 0.19, " +
                    "montantTTC REAL DEFAULT 0.0, " +
                    "montantPaye REAL DEFAULT 0.0, " +
                    "modePaiement TEXT, " +
                    "statut TEXT DEFAULT 'En attente', " +
                    "idClient INTEGER NOT NULL, " +
                    "idDossier INTEGER)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Table 'Facture' créée/vérifiée");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur création table Facture: " + e.getMessage());
        }
    }
    
    // 2. Ajouter une facture
    public boolean ajouterFacture(Facture facture) {
        // Assurer que la table existe
        creerTableFacture();
        
        String sql = "INSERT INTO Facture (numero, dateFacture, dateEcheance, description, " +
                     "montantHT, tva, montantTTC, montantPaye, modePaiement, statut, idClient, idDossier) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, facture.getNumero());
            pstmt.setString(2, facture.getDateFacture().toString());
            
            if (facture.getDateEcheance() != null) {
                pstmt.setString(3, facture.getDateEcheance().toString());
            } else {
                pstmt.setNull(3, Types.VARCHAR);
            }
            
            pstmt.setString(4, facture.getDescription());
            pstmt.setDouble(5, facture.getMontantHT());
            pstmt.setDouble(6, facture.getTva());
            pstmt.setDouble(7, facture.getMontantTTC());
            pstmt.setDouble(8, facture.getMontantPaye());
            pstmt.setString(9, facture.getModePaiement());
            pstmt.setString(10, facture.getStatut());
            pstmt.setInt(11, facture.getIdClient());
            
            if (facture.getIdDossier() > 0) {
                pstmt.setInt(12, facture.getIdDossier());
            } else {
                pstmt.setNull(12, Types.INTEGER);
            }
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Facture ajoutée : " + facture.getNumero());
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur ajout facture: " + e.getMessage());
            return false;
        }
    }
    
    // 3. Récupérer toutes les factures
    public List<Facture> getAllFactures() {
        List<Facture> factures = new ArrayList<>();
        creerTableFacture();
        
        String sql = "SELECT * FROM Facture ORDER BY dateFacture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Facture facture = mapResultSetToFacture(rs);
                factures.add(facture);
            }
            
            System.out.println("✅ " + factures.size() + " factures récupérées");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur récupération factures: " + e.getMessage());
        }
        return factures;
    }
    
    // 4. Récupérer une facture par ID
    public Facture getFactureById(int idFacture) {
        creerTableFacture();
        String sql = "SELECT * FROM Facture WHERE idFacture = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idFacture);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToFacture(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche facture par ID: " + e.getMessage());
        }
        return null;
    }
    
    // 5. Récupérer une facture par numéro
    public Facture getFactureByNumero(String numero) {
        creerTableFacture();
        String sql = "SELECT * FROM Facture WHERE numero = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, numero);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToFacture(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche par numéro: " + e.getMessage());
        }
        return null;
    }
    
    // 6. Récupérer les factures d'un client
    public List<Facture> getFacturesParClient(int idClient) {
        List<Facture> factures = new ArrayList<>();
        creerTableFacture();
        
        String sql = "SELECT * FROM Facture WHERE idClient = ? ORDER BY dateFacture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClient);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Facture facture = mapResultSetToFacture(rs);
                factures.add(facture);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur factures par client: " + e.getMessage());
        }
        return factures;
    }
    
    // 7. Récupérer les factures d'un dossier
    public List<Facture> getFacturesParDossier(int idDossier) {
        List<Facture> factures = new ArrayList<>();
        creerTableFacture();
        
        String sql = "SELECT * FROM Facture WHERE idDossier = ? ORDER BY dateFacture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idDossier);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Facture facture = mapResultSetToFacture(rs);
                factures.add(facture);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur factures par dossier: " + e.getMessage());
        }
        return factures;
    }
    
    // 8. Récupérer les factures impayées
    public List<Facture> getFacturesImpayees() {
        List<Facture> factures = new ArrayList<>();
        creerTableFacture();
        
        String sql = "SELECT * FROM Facture WHERE montantPaye < montantTTC OR statut != 'Payée' ORDER BY dateEcheance";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Facture facture = mapResultSetToFacture(rs);
                factures.add(facture);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur factures impayées: " + e.getMessage());
        }
        return factures;
    }
    
    // 9. Récupérer les factures échues (date d'échéance dépassée)
    public List<Facture> getFacturesEchues() {
        List<Facture> factures = new ArrayList<>();
        creerTableFacture();
        
        String sql = "SELECT * FROM Facture WHERE dateEcheance < date('now') AND " +
                    "(montantPaye < montantTTC OR statut != 'Payée') ORDER BY dateEcheance";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Facture facture = mapResultSetToFacture(rs);
                factures.add(facture);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur factures échues: " + e.getMessage());
        }
        return factures;
    }
    
    // 10. Modifier une facture
    public boolean modifierFacture(Facture facture) {
        creerTableFacture();
        
        String sql = "UPDATE Facture SET numero = ?, dateFacture = ?, dateEcheance = ?, " +
                     "description = ?, montantHT = ?, tva = ?, montantTTC = ?, " +
                     "montantPaye = ?, modePaiement = ?, statut = ?, idClient = ?, idDossier = ? " +
                     "WHERE idFacture = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, facture.getNumero());
            pstmt.setString(2, facture.getDateFacture().toString());
            
            if (facture.getDateEcheance() != null) {
                pstmt.setString(3, facture.getDateEcheance().toString());
            } else {
                pstmt.setNull(3, Types.VARCHAR);
            }
            
            pstmt.setString(4, facture.getDescription());
            pstmt.setDouble(5, facture.getMontantHT());
            pstmt.setDouble(6, facture.getTva());
            pstmt.setDouble(7, facture.getMontantTTC());
            pstmt.setDouble(8, facture.getMontantPaye());
            pstmt.setString(9, facture.getModePaiement());
            pstmt.setString(10, facture.getStatut());
            pstmt.setInt(11, facture.getIdClient());
            
            if (facture.getIdDossier() > 0) {
                pstmt.setInt(12, facture.getIdDossier());
            } else {
                pstmt.setNull(12, Types.INTEGER);
            }
            
            pstmt.setInt(13, facture.getIdFacture());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur modification facture: " + e.getMessage());
            return false;
        }
    }
    
    // 11. Enregistrer un paiement
    public boolean enregistrerPaiement(int idFacture, double montant, String modePaiement) {
        creerTableFacture();
        
        // D'abord récupérer la facture
        Facture facture = getFactureById(idFacture);
        if (facture == null) {
            return false;
        }
        
        double nouveauMontantPaye = facture.getMontantPaye() + montant;
        facture.setMontantPaye(nouveauMontantPaye);
        facture.setModePaiement(modePaiement);
        
        // Mettre à jour le statut
        if (nouveauMontantPaye >= facture.getMontantTTC()) {
            facture.setStatut("Payée");
        } else if (nouveauMontantPaye > 0) {
            facture.setStatut("Partiellement payée");
        }
        
        return modifierFacture(facture);
    }
    
    // 12. Marquer comme payée
    public boolean marquerCommePayee(int idFacture, String modePaiement) {
        creerTableFacture();
        
        String sql = "UPDATE Facture SET statut = 'Payée', montantPaye = montantTTC, " +
                     "modePaiement = ? WHERE idFacture = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, modePaiement);
            pstmt.setInt(2, idFacture);
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur marquer comme payée: " + e.getMessage());
            return false;
        }
    }
    
    // 13. Supprimer une facture
    public boolean supprimerFacture(int idFacture) {
        creerTableFacture();
        String sql = "DELETE FROM Facture WHERE idFacture = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idFacture);
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur suppression facture: " + e.getMessage());
            return false;
        }
    }
    
    // 14. Rechercher des factures
    public List<Facture> rechercherFactures(String motCle) {
        List<Facture> factures = new ArrayList<>();
        creerTableFacture();
        
        String sql = "SELECT * FROM Facture WHERE " +
                     "numero LIKE ? OR " +
                     "description LIKE ? OR " +
                     "statut LIKE ? OR " +
                     "modePaiement LIKE ? " +
                     "ORDER BY dateFacture DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String recherche = "%" + motCle + "%";
            pstmt.setString(1, recherche);
            pstmt.setString(2, recherche);
            pstmt.setString(3, recherche);
            pstmt.setString(4, recherche);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Facture facture = mapResultSetToFacture(rs);
                factures.add(facture);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche factures: " + e.getMessage());
        }
        return factures;
    }
    
    // 15. Compter les factures par statut
    public int countFacturesParStatut(String statut) {
        creerTableFacture();
        String sql = "SELECT COUNT(*) as total FROM Facture WHERE statut = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, statut);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur comptage factures: " + e.getMessage());
        }
        return 0;
    }
    
    // 16. Calculer le total des factures
    public double getTotalFactures() {
        creerTableFacture();
        String sql = "SELECT SUM(montantTTC) as total FROM Facture";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur calcul total: " + e.getMessage());
        }
        return 0.0;
    }
    
    // 17. Calculer le total des paiements
    public double getTotalPaiements() {
        creerTableFacture();
        String sql = "SELECT SUM(montantPaye) as total FROM Facture";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur calcul paiements: " + e.getMessage());
        }
        return 0.0;
    }
    
    // 18. Calculer le total impayé
    public double getTotalImpaye() {
        return getTotalFactures() - getTotalPaiements();
    }
    
    // 19. Vérifier si numéro existe déjà
    public boolean numeroExiste(String numero) {
        creerTableFacture();
        String sql = "SELECT COUNT(*) as count FROM Facture WHERE numero = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, numero);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur vérification numéro: " + e.getMessage());
        }
        return false;
    }
    
    // Méthode utilitaire pour mapper ResultSet à Facture
    private Facture mapResultSetToFacture(ResultSet rs) throws SQLException {
        Facture facture = new Facture();
        facture.setIdFacture(rs.getInt("idFacture"));
        facture.setNumero(rs.getString("numero"));
        
        // Gestion des dates
        try {
            String dateFactureStr = rs.getString("dateFacture");
            if (dateFactureStr != null) {
                facture.setDateFacture(new Date(java.sql.Timestamp.valueOf(dateFactureStr).getTime()));
            }
            
            String dateEcheanceStr = rs.getString("dateEcheance");
            if (dateEcheanceStr != null && !dateEcheanceStr.isEmpty()) {
                facture.setDateEcheance(new Date(java.sql.Timestamp.valueOf(dateEcheanceStr).getTime()));
            }
        } catch (Exception e) {
            facture.setDateFacture(new Date());
        }
        
        facture.setDescription(rs.getString("description"));
        facture.setMontantHT(rs.getDouble("montantHT"));
        facture.setTva(rs.getDouble("tva"));
        facture.setMontantTTC(rs.getDouble("montantTTC"));
        facture.setMontantPaye(rs.getDouble("montantPaye"));
        facture.setModePaiement(rs.getString("modePaiement"));
        facture.setStatut(rs.getString("statut"));
        facture.setIdClient(rs.getInt("idClient"));
        facture.setIdDossier(rs.getInt("idDossier"));
        
        return facture;
    }
    
    // 20. Méthode de test
    public void testerDAO() {
        System.out.println("\n=== TEST FACTURE DAO ===");
        
        // Tester la connexion
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connexion OK");
        } else {
            System.out.println("❌ Connexion échouée");
            return;
        }
        
        // Créer table
        System.out.println("\n1. Création table Facture...");
        creerTableFacture();
        
        // Ajouter une facture test
        System.out.println("\n2. Ajout d'une facture test...");
        Facture testFacture = new Facture("FAC-2025-001", new Date(), 50000.0, 1);
        testFacture.setDescription("Honoraires consultation initiale");
        testFacture.setDateEcheance(new Date(System.currentTimeMillis() + 30L * 24 * 60 * 60 * 1000)); // +30 jours
        testFacture.setIdDossier(1);
        
        boolean ajoute = ajouterFacture(testFacture);
        System.out.println("   Résultat: " + (ajoute ? "✅ Réussi" : "❌ Échec"));
        
        // Ajouter une autre facture
        Facture testFacture2 = new Facture("FAC-2025-002", new Date(), 75000.0, 2);
        testFacture2.setDescription("Honoraires audience");
        ajouterFacture(testFacture2);
        
        // Lister les factures
        System.out.println("\n3. Liste des factures...");
        List<Facture> factures = getAllFactures();
        
        if (factures.isEmpty()) {
            System.out.println("   Aucune facture trouvée");
        } else {
            for (Facture facture : factures) {
                System.out.println("   - " + facture.getNumero() + 
                                 " : " + facture.getMontantTTC() + " DA" +
                                 " (" + facture.getStatut() + ")");
            }
        }
        
        // Factures impayées
        System.out.println("\n4. Factures impayées...");
        List<Facture> impayees = getFacturesImpayees();
        System.out.println("   Nombre: " + impayees.size());
        
        // Statistiques financières
        System.out.println("\n5. Statistiques financières...");
        double totalFactures = getTotalFactures();
        double totalPaiements = getTotalPaiements();
        double totalImpaye = getTotalImpaye();
        
        System.out.println("   Total factures: " + totalFactures + " DA");
        System.out.println("   Total payé: " + totalPaiements + " DA");
        System.out.println("   Total impayé: " + totalImpaye + " DA");
        
        // Tester un paiement
        System.out.println("\n6. Test paiement...");
        if (!factures.isEmpty()) {
            boolean paiementReussi = enregistrerPaiement(factures.get(0).getIdFacture(), 25000.0, "Espèces");
            System.out.println("   Paiement: " + (paiementReussi ? "✅ Réussi" : "❌ Échec"));
        }
        
        System.out.println("\n=== FIN TEST ===");
    }
    
    // Main pour tester
    public static void main(String[] args) {
        Facturedao dao = new Facturedao();
        dao.testerDAO();
    }
}
