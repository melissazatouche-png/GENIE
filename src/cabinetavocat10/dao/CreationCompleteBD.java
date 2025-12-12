package cabinetavocat10.dao;

public class CreationCompleteBD {
    public static void main(String[] args) {
        System.out.println("=== CRÉATION DES TABLES ===");
        
        // Tester la connexion
        DatabaseConnection.testConnection();
        
        // Créer seulement les tables (sans données d'exemple)
        System.out.println("\nCréation des tables...");
        
        new Avocatdao().creerTableAvocat();
        System.out.println("✅ Table Avocat");
        
        new Clientdao().creerTableClient();
        System.out.println("✅ Table Client");
        
        new Dossierdao().creerTableDossier();
        System.out.println("✅ Table Dossier");
        
        new RendezVousdao().creerTableRendezVous();
        System.out.println("✅ Table RendezVous");
        
        new Facturedao().creerTableFacture();
        System.out.println("✅ Table Facture");
        
        Utilisateurdao userDAO = new Utilisateurdao();
        userDAO.creerTableUtilisateur();
        System.out.println("✅ Table Utilisateur");
        
        // Ajouter seulement les utilisateurs par défaut
        System.out.println("\nAjout utilisateurs par défaut...");
        userDAO.initialiserUtilisateursDefaut();
        
        System.out.println("\n✅ BASE DE DONNÉES PRÊTE !");
        System.out.println("Fichier : cabinet_avocat.db");
    }
}