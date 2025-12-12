package cabinetavocat10.dao;

import cabinetavocat10.beans.Client;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Clientdao {
    
    // 1. Créer la table Client si elle n'existe pas
    public void creerTableClient() {
        String sql = "CREATE TABLE IF NOT EXISTS Client (" +
                    "idClient INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nom TEXT NOT NULL, " +
                    "prenom TEXT NOT NULL, " +
                    "telephone TEXT, " +
                    "email TEXT, " +
                    "UNIQUE(nom, prenom, telephone))";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute(sql);
            System.out.println("✅ Table 'Client' créée/vérifiée");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur création table Client: " + e.getMessage());
        }
    }
    
    // 2. Ajouter un client
    public boolean ajouterClient(Client client) {
        // Assurer que la table existe
        creerTableClient();
        
        String sql = "INSERT INTO Client (nom, prenom, telephone, email) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, client.getNom());
            pstmt.setString(2, client.getPrenom());
            pstmt.setString(3, client.getTelephone());
            pstmt.setString(4, client.getEmail());
            
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Client ajouté : " + client.getNomComplet());
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur ajout client: " + e.getMessage());
            return false;
        }
    }
    
    // 3. Récupérer tous les clients
    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        creerTableClient();
        
        String sql = "SELECT * FROM Client ORDER BY nom, prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Client client = mapResultSetToClient(rs);
                clients.add(client);
            }
            
            System.out.println("✅ " + clients.size() + " clients récupérés");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur récupération clients: " + e.getMessage());
        }
        return clients;
    }
    
    // 4. Récupérer un client par ID
    public Client getClientById(int idClient) {
        creerTableClient();
        String sql = "SELECT * FROM Client WHERE idClient = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClient);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToClient(rs);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche client par ID: " + e.getMessage());
        }
        return null;
    }
    
    // 5. Modifier un client
    public boolean modifierClient(Client client) {
        creerTableClient();
        
        String sql = "UPDATE Client SET nom = ?, prenom = ?, telephone = ?, email = ? WHERE idClient = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, client.getNom());
            pstmt.setString(2, client.getPrenom());
            pstmt.setString(3, client.getTelephone());
            pstmt.setString(4, client.getEmail());
            pstmt.setInt(5, client.getIdClient());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur modification client: " + e.getMessage());
            return false;
        }
    }
    
    // 6. Supprimer un client
    public boolean supprimerClient(int idClient) {
        creerTableClient();
        String sql = "DELETE FROM Client WHERE idClient = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idClient);
            int rows = pstmt.executeUpdate();
            return rows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur suppression client: " + e.getMessage());
            return false;
        }
    }
    
    // 7. Rechercher des clients
    public List<Client> rechercherClients(String motCle) {
        List<Client> clients = new ArrayList<>();
        creerTableClient();
        
        String sql = "SELECT * FROM Client WHERE " +
                     "nom LIKE ? OR " +
                     "prenom LIKE ? OR " +
                     "telephone LIKE ? OR " +
                     "email LIKE ? " +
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
                Client client = mapResultSetToClient(rs);
                clients.add(client);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche clients: " + e.getMessage());
        }
        return clients;
    }
    
    // 8. Rechercher client par nom exact
    public List<Client> getClientsParNom(String nom) {
        List<Client> clients = new ArrayList<>();
        creerTableClient();
        
        String sql = "SELECT * FROM Client WHERE nom = ? ORDER BY prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nom);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Client client = mapResultSetToClient(rs);
                clients.add(client);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur recherche par nom: " + e.getMessage());
        }
        return clients;
    }
    
    // 9. Compter le nombre total de clients
    public int countClients() {
        creerTableClient();
        String sql = "SELECT COUNT(*) as total FROM Client";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur comptage clients: " + e.getMessage());
        }
        return 0;
    }
    
    // 10. Vérifier si client existe (par nom et prénom)
    public boolean clientExiste(String nom, String prenom) {
        creerTableClient();
        String sql = "SELECT COUNT(*) as count FROM Client WHERE nom = ? AND prenom = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur vérification client: " + e.getMessage());
        }
        return false;
    }
    
    // 11. Récupérer les derniers clients ajoutés
    public List<Client> getDerniersClients(int limite) {
        List<Client> clients = new ArrayList<>();
        creerTableClient();
        
        String sql = "SELECT * FROM Client ORDER BY idClient DESC LIMIT ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, limite);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Client client = mapResultSetToClient(rs);
                clients.add(client);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur derniers clients: " + e.getMessage());
        }
        return clients;
    }
    
    // Méthode utilitaire pour mapper ResultSet à Client
    private Client mapResultSetToClient(ResultSet rs) throws SQLException {
        Client client = new Client();
        client.setIdClient(rs.getInt("idClient"));
        client.setNom(rs.getString("nom"));
        client.setPrenom(rs.getString("prenom"));
        client.setTelephone(rs.getString("telephone"));
        client.setEmail(rs.getString("email"));
        return client;
    }
    
    // 12. Méthode de test
    public void testerDAO() {
        System.out.println("\n=== TEST CLIENT DAO ===");
        
        // Tester la connexion
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connexion OK");
        } else {
            System.out.println("❌ Connexion échouée");
            return;
        }
        
        // Créer table
        System.out.println("\n1. Création table Client...");
        creerTableClient();
        
        // Ajouter un client test
        System.out.println("\n2. Ajout d'un client test...");
        Client testClient = new Client("Dupont", "Marie", "0555123456", "marie.dupont@email.com");
        
        boolean ajoute = ajouterClient(testClient);
        System.out.println("   Résultat: " + (ajoute ? "✅ Réussi" : "❌ Échec"));
        
        // Ajouter un autre client
        Client testClient2 = new Client("Martin", "Pierre", "0555123457", "pierre.martin@email.com");
        ajouterClient(testClient2);
        
        // Lister les clients
        System.out.println("\n3. Liste des clients...");
        List<Client> clients = getAllClients();
        
        if (clients.isEmpty()) {
            System.out.println("   Aucun client trouvé");
        } else {
            for (Client client : clients) {
                System.out.println("   - " + client.getNomComplet() + 
                                 " (" + client.getTelephone() + ")");
            }
        }
        
        // Compter
        System.out.println("\n4. Statistiques...");
        int total = countClients();
        System.out.println("   Total clients: " + total);
        
        // Rechercher
        System.out.println("\n5. Recherche 'Dupont'...");
        List<Client> resultats = rechercherClients("Dupont");
        System.out.println("   Trouvés: " + resultats.size());
        
        System.out.println("\n=== FIN TEST ===");
    }
    
    // Main pour tester
    public static void main(String[] args) {
        Clientdao dao = new Clientdao();
        dao.testerDAO();
    }
}