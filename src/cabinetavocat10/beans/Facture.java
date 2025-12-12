package cabinetavocat10.beans;

import java.util.Date;

public class Facture {
    private int idFacture;
    private String numero;
    private Date dateFacture;
    private Date dateEcheance;
    private String description;
    private double montantHT;
    private double tva;
    private double montantTTC;
    private double montantPaye;
    private String modePaiement;
    private String statut;
    private int idClient;
    private int idDossier;

    public Facture() {
        this.dateFacture = new Date();
        this.statut = "En attente";
        this.tva = 0.19;
        this.montantHT = 0.0;
        this.montantTTC = 0.0;
        this.montantPaye = 0.0;
    }

    public Facture(String numero, Date dateFacture, double montantHT, int idClient) {
        this.numero = numero;
        this.dateFacture = dateFacture;
        this.montantHT = montantHT;
        this.idClient = idClient;
        this.statut = "En attente";
        this.tva = 0.19;
        this.calculerTTC();
    }

    public int getIdFacture() { return idFacture; }
    public void setIdFacture(int idFacture) { this.idFacture = idFacture; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public Date getDateFacture() { return dateFacture; }
    public void setDateFacture(Date dateFacture) { this.dateFacture = dateFacture; }

    public Date getDateEcheance() { return dateEcheance; }
    public void setDateEcheance(Date dateEcheance) { this.dateEcheance = dateEcheance; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getMontantHT() { return montantHT; }
    public void setMontantHT(double montantHT) { 
        this.montantHT = montantHT; 
        this.calculerTTC();
    }

    public double getTva() { return tva; }
    public void setTva(double tva) { 
        this.tva = tva; 
        this.calculerTTC();
    }

    public double getMontantTTC() { return montantTTC; }
    public void setMontantTTC(double montantTTC) { this.montantTTC = montantTTC; }

    public double getMontantPaye() { return montantPaye; }
    public void setMontantPaye(double montantPaye) { this.montantPaye = montantPaye; }

    public String getModePaiement() { return modePaiement; }
    public void setModePaiement(String modePaiement) { this.modePaiement = modePaiement; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public int getIdDossier() { return idDossier; }
    public void setIdDossier(int idDossier) { this.idDossier = idDossier; }

    public void calculerTTC() {
        this.montantTTC = this.montantHT * (1 + this.tva);
    }

    public double getResteAPayer() {
        return this.montantTTC - this.montantPaye;
    }

    @Override
    public String toString() { return numero + " - " + montantTTC + " DA - " + statut; }
}