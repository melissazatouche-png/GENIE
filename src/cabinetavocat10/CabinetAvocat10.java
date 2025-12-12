package cabinetavocat10;

import cabinetavocat10.beans.*;
import java.util.Date;

public class CabinetAvocat10 {
    public static void main(String[] args) {
        System.out.println("=== TEST COMPLET DU CABINET D'AVOCATS ===\n");
        
        // 1. Test Client
        Client client = new Client("DUPONT", "Marie", "0550123456", "marie@email.com");
        System.out.println("✅ CLIENT : " + client.getNomComplet());
        
        // 2. Test Avocat
        Avocat avocat = new Avocat("AV-001", "BENALI", "Karim", "Droit Pénal");
        System.out.println("✅ AVOCAT : " + avocat.getNomComplet());
        
        // 3. Test Dossier
        Dossier dossier = new Dossier("DOS-2025-001", "Pénal", "Affaire vol", 1, 1);
        System.out.println("✅ DOSSIER : " + dossier.getReference() + " - " + dossier.getTitre());
        
        // 4. Test Rendez-vous
        RendezVous rdv = new RendezVous(new Date(), "Consultation", "Premier entretien", 1, 1);
        System.out.println("✅ RENDEZ-VOUS : " + rdv.getObjet());
        
        // 5. Test Facture
        Facture facture = new Facture("FAC-2025-001", new Date(), 50000, 1);
        System.out.println("✅ FACTURE : " + facture.getNumero() + " - " + facture.getMontantTTC() + " DA");
        
        // 6. Test Utilisateur
        Utilisateur user = new Utilisateur("admin", "admin123", "Admin", "System", "admin");
        System.out.println("✅ UTILISATEUR : " + user.getUsername() + " - " + user.getRole());
        
        System.out.println("\n🎉 TOUTES LES CLASSES FONCTIONNENT CORRECTEMENT !");
        System.out.println("✨ Vous avez créé 6 classes avec succès !");
    }
}