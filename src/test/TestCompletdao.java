/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package test;
import cabinetavocat10.dao.*;
/**
 *
 * @author LENOVO
 */
public class TestCompletdao {
  
    public static void main(String[] args) {
        System.out.println("=== TEST COMPLET DES DAO ===\n");
        
        System.out.println("Test 1: UtilisateurDAO");
        System.out.println("----------------------");
        Utilisateurdao userDAO = new Utilisateurdao();
        try {
            userDAO.creerTableUtilisateur();
            System.out.println("✅ Table Utilisateur créée");
        } catch (Exception e) {
            System.out.println("❌ Erreur: " + e.getMessage());
        }
        
        System.out.println("\nTest 2: ClientDAO");
        System.out.println("-----------------");
        Clientdao clientDAO = new Clientdao();
        try {
            clientDAO.creerTableClient();
            System.out.println("✅ Table Client créée");
        } catch (Exception e) {
            System.out.println("❌ Erreur: " + e.getMessage());
        }
        
        System.out.println("\nTest 3: AvocatDAO");
        System.out.println("-----------------");
        Avocatdao avocatDAO = new Avocatdao();
        try {
            avocatDAO.creerTableAvocat();
            System.out.println("✅ Table Avocat créée");
        } catch (Exception e) {
            System.out.println("❌ Erreur: " + e.getMessage());
        }
        
        System.out.println("\nTest 4: DossierDAO");
        System.out.println("------------------");
        Dossierdao dossierDAO = new Dossierdao();
        try {
            dossierDAO.creerTableDossier();
            System.out.println("✅ Table Dossier créée");
        } catch (Exception e) {
            System.out.println("❌ Erreur: " + e.getMessage());
        }
        
        System.out.println("\nTest 5: RendezVousDAO");
        System.out.println("---------------------");
        RendezVousdao rdvDAO = new RendezVousdao();
        try {
            rdvDAO.creerTableRendezVous();
            System.out.println("✅ Table RendezVous créée");
        } catch (Exception e) {
            System.out.println("❌ Erreur: " + e.getMessage());
        }
        
        System.out.println("\nTest 6: FactureDAO");
        System.out.println("------------------");
        Facturedao factureDAO = new Facturedao();
        try {
            factureDAO.creerTableFacture();
            System.out.println("✅ Table Facture créée");
        } catch (Exception e) {
            System.out.println("❌ Erreur: " + e.getMessage());
        }
        
        System.out.println("\n=================================");
        System.out.println("🎉 TOUS LES TESTS SONT TERMINÉS !");
        System.out.println("=================================");
    }
}
